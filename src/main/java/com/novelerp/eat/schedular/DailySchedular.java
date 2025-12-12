package com.novelerp.eat.schedular;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import org.apache.commons.lang.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.novelerp.alkyl.dto.AdvanceShipmentNoticeDto;
import com.novelerp.alkyl.dto.AdvanceShipmentNoticeLineDto;
import com.novelerp.alkyl.dto.OCRASNDto;
import com.novelerp.alkyl.dto.OCRASNItemDto;
import com.novelerp.alkyl.dto.OCRInvoiceDto;
import com.novelerp.alkyl.dto.OCRInvoiceItem;
import com.novelerp.alkyl.dto.OCRSSNDto;
import com.novelerp.alkyl.dto.OCRSSNItem;
import com.novelerp.alkyl.service.AdvanceShipmentNoticeLineService;
import com.novelerp.alkyl.service.AdvanceShipmentNoticeService;
import com.novelerp.appbase.master.service.AttachmentService;
import com.novelerp.appbase.master.service.FinancialYearService;
import com.novelerp.appbase.master.service.PartnerOrgService;
import com.novelerp.appbase.util.AppBaseConstant;
import com.novelerp.appcontext.service.BPartnerService;
import com.novelerp.appcontext.service.MediaService;
import com.novelerp.appcontext.service.UserService;
import com.novelerp.appcontext.service.impl.AbstractContextServiceImpl;
import com.novelerp.eat.service.ReminderMailService;
import com.novelerp.eat.service.SMSService;

@Controller
@EnableScheduling
@Configuration
public class DailySchedular {

	private Logger Log = LoggerFactory.getLogger(DailySchedular.class);

	@Autowired
	private BPartnerService partnerService;
	@Autowired
	private UserService userService;
	@Autowired
	private PartnerOrgService partnerOrgService;
	@Autowired
	private SMSService smsService;
	@Autowired
	private FinancialYearService financialYearService;
	@Autowired
	private ReminderMailService reminderMailService;

	@Autowired
	private AdvanceShipmentNoticeService asnService;
	@Autowired
	private AdvanceShipmentNoticeLineService asnLineService;
	@Autowired
	private AttachmentService attachmentService;
	
	
	@Autowired
	/*@Qualifier(AppBaseConstant.SFTP_MEDIA_SERVICE_IMPL)*/
//    @Qualifier(AppBaseConstant.LOCAL_MEDIA_SERVICE_IMPL)
    @Qualifier(AppBaseConstant.FTP_MEDIA_SERVICE_IMPL)
	private MediaService mediaService;

	@RequestMapping(value = { "/dailySchedule" }, method = RequestMethod.GET)
	//@Scheduled(cron = AppBaseConstant.SCHEDULAR_TIME_OCR)
	public void dailySchedulingTask() {  
		Log.info("..in dailySchedulingTask method.."); 
		try{
			List<AdvanceShipmentNoticeDto> asnList = asnService.getASNForProcessing();
			for(AdvanceShipmentNoticeDto asn : asnList) {
				byte[] invBytes = mediaService.getBISFromAttachment(asn.getInvoice());
				
				String ocrResp = uploadFileAndGetJsonResponse("http://localhost:8080/api/gemini/process-invoice/",invBytes,asn.getInvoice().getFileName());
				System.out.println(ocrResp);
				ObjectMapper mapper = new ObjectMapper();
				String jsonString = null;
				String webserviceURL = null;
				OCRInvoiceDto ocrInvoiceDto = mapper.readValue(ocrResp, OCRInvoiceDto.class);
				if(null!=asn.getAdvanceShipmentNoticeNo() && asn.getPo().getPstyp()!="9") {
					webserviceURL="https://172.18.2.29:44300/sap/bc/yweb03_WS_71?sap-client=100&json=";
					OCRASNDto ocrASNDto = new OCRASNDto();
					ocrASNDto.setAdvanceShipmentNoticeNo(asn.getAdvanceShipmentNoticeNo().toString());
					ocrASNDto.setVendor_code(asn.getPo().getVendorCode());
					ocrASNDto.setFinal_amount(ocrInvoiceDto.getInvoice_data().getFinal_amount());
					ocrASNDto.setInvoice_date(ocrInvoiceDto.getInvoice_data().getInvoice_date());
					ocrASNDto.setInvoice_no(ocrInvoiceDto.getInvoice_data().getInvoice_no());
					ocrASNDto.setPo_date(getOCRDate(asn.getPo().getDate().toString(), null));
					ocrASNDto.setPo_no(ocrInvoiceDto.getInvoice_data().getPo_no());
					ocrASNDto.setGrn_NO_103(asn.getSap103Id());
					ocrASNDto.setGrn_NO_105(asn.getGrnId());
					ocrASNDto.setPosting_date(asn.getPostingDate());
					List<AdvanceShipmentNoticeLineDto> lineDto=asnLineService.findDtos("getASNLinesByASNId", AbstractContextServiceImpl.getParamMap("asnId", asn.getAdvanceShipmentNoticeId()));
					List<OCRASNItemDto> list = new ArrayList<>();
					for(AdvanceShipmentNoticeLineDto dto:lineDto) {
					
						for(OCRInvoiceItem ocritem:ocrInvoiceDto.getInvoice_data().getItem()) {
							OCRASNItemDto ocrAsnDto = new OCRASNItemDto();
							BigDecimal totalAmountGst =
							        new BigDecimal(sanitizeAmount(ocritem.getAmount()))
							            .add(new BigDecimal(sanitizeAmount(
							                    ocritem.getCgst() != null && ocritem.getCgst().getAmount() != null
							                            ? ocritem.getCgst().getAmount()
							                            : "0"
							            )))
							            .add(new BigDecimal(sanitizeAmount(
							                    ocritem.getIgst() != null && ocritem.getIgst().getAmount() != null
							                            ? ocritem.getIgst().getAmount()
							                            : "0"
							            )))
							            .add(new BigDecimal(sanitizeAmount(
							                    ocritem.getSgst() != null && ocritem.getSgst().getAmount() != null
							                            ? ocritem.getSgst().getAmount()
							                            : "0"
							            )));	
								
							ocrAsnDto.setInvoice_amount_with_gst(totalAmountGst.stripTrailingZeros().toPlainString());
							ocrAsnDto.setLine_no(dto.getPoLine().getLineItemNumber()); 
							ocrAsnDto.setMaterial_code(dto.getPoLine().getCode());
							ocrAsnDto.setGrn_qty(Double.toString(dto.getConfirmQuantity()));
							ocrAsnDto.setItem_qty(Double.toString(dto.getPoLine().getPoQuantity()));
							ocrAsnDto.setCgst_percent(ocritem.getCgst().getAmount());
							ocrAsnDto.setCgst_rate(ocritem.getCgst().getRate());
							ocrAsnDto.setIgst_percent(ocritem.getIgst().getAmount());
							ocrAsnDto.setIgst_rate(ocritem.getIgst().getRate());
							ocrAsnDto.setSgst_percent(ocritem.getSgst().getAmount());
							ocrAsnDto.setSgst_rate(ocritem.getSgst().getRate());
							list.add(ocrAsnDto);
						}
					
					}
					ocrASNDto.setItem(list);
					jsonString=mapper.writeValueAsString(ocrASNDto);
					
				}else {
					webserviceURL="https://172.18.2.29:44300/sap/bc/yweb03_WS_68?sap-client=100&json=";
					OCRASNDto ocrASNDto = new OCRASNDto();
					ocrASNDto.setAdvanceShipmentNoticeNo(asn.getAdvanceShipmentNoticeNo().toString());
					ocrASNDto.setVendor_code(asn.getPo().getVendorCode());
					ocrASNDto.setFinal_amount(ocrInvoiceDto.getInvoice_data().getFinal_amount());
					ocrASNDto.setInvoice_date(ocrInvoiceDto.getInvoice_data().getInvoice_date());
					ocrASNDto.setInvoice_no(ocrInvoiceDto.getInvoice_data().getInvoice_no());
					ocrASNDto.setPo_date(getOCRDate(asn.getPo().getDate().toString(), null));
					ocrASNDto.setPo_no(ocrInvoiceDto.getInvoice_data().getPo_no());
					ocrASNDto.setPosting_date(asn.getPostingDate());
					List<AdvanceShipmentNoticeLineDto> lineDto=asnLineService.findDtos("getServiceLineByASNId", AbstractContextServiceImpl.getParamMap("asnId", asn.getAdvanceShipmentNoticeId()));
					List<OCRASNItemDto> list = new ArrayList<>();
					for(AdvanceShipmentNoticeLineDto dto:lineDto) {
					
						for(OCRInvoiceItem ocritem:ocrInvoiceDto.getInvoice_data().getItem()) {
							OCRASNItemDto ocrAsnDto = new OCRASNItemDto();
							BigDecimal totalAmountGst =
							        new BigDecimal(sanitizeAmount(ocritem.getAmount()))
							            .add(new BigDecimal(sanitizeAmount(
							                    ocritem.getCgst() != null && ocritem.getCgst().getAmount() != null
							                            ? ocritem.getCgst().getAmount()
							                            : "0"
							            )))
							            .add(new BigDecimal(sanitizeAmount(
							                    ocritem.getIgst() != null && ocritem.getIgst().getAmount() != null
							                            ? ocritem.getIgst().getAmount()
							                            : "0"
							            )))
							            .add(new BigDecimal(sanitizeAmount(
							                    ocritem.getSgst() != null && ocritem.getSgst().getAmount() != null
							                            ? ocritem.getSgst().getAmount()
							                            : "0"
							            )));	
								
							ocrAsnDto.setInvoice_amount_with_gst(totalAmountGst.stripTrailingZeros().toPlainString());
							ocrAsnDto.setLine_no(dto.getPoLine().getLineItemNumber()); 
							ocrAsnDto.setGrn_qty(Double.toString(dto.getConfirmQuantity()));
							ocrAsnDto.setItem_qty(Double.toString(dto.getPoLine().getPoQuantity()));
							ocrAsnDto.setCgst_percent(ocritem.getCgst().getAmount());
							ocrAsnDto.setCgst_rate(ocritem.getCgst().getRate());
							ocrAsnDto.setIgst_percent(ocritem.getIgst().getAmount());
							ocrAsnDto.setIgst_rate(ocritem.getIgst().getRate());
							ocrAsnDto.setSgst_percent(ocritem.getSgst().getAmount());
							ocrAsnDto.setSgst_rate(ocritem.getSgst().getRate());
							list.add(ocrAsnDto);
						}
					
					}
					ocrASNDto.setItem(list);
					jsonString=mapper.writeValueAsString(ocrASNDto);
					
				}
				//String sapResp = forwardJsonToSap("https://172.18.2.29:44300/sap/bc/yweb03_WS_71?sap-client=100&json=", ocrInvoiceDto);
				TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
					public java.security.cert.X509Certificate[] getAcceptedIssuers() {
						return null;
					}

					public void checkClientTrusted(X509Certificate[] certs, String authType) {
					}

					public void checkServerTrusted(X509Certificate[] certs, String authType) {
					}
				} };

				// Install the all-trusting trust manager
				SSLContext sc = null;
				try {
					sc = SSLContext.getInstance("SSL");
				} catch (NoSuchAlgorithmException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				try {
					sc.init(null, trustAllCerts, new java.security.SecureRandom());
				} catch (KeyManagementException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());

				// Create all-trusting host name verifier
				HostnameVerifier allHostsValid = new HostnameVerifier() {
					public boolean verify(String hostname, SSLSession session) {
						return true;
					}
				};

				// Install the all-trusting host verifier
				HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
				ObjectMapper mapper1 = new ObjectMapper();
				
				String url = webserviceURL+ jsonString;
			
				System.out.println(url);

				URLConnection request = null;
				
				try {
					//URL u = new URL(url);
					URL u = new URL(url.replace(" ","%20"));
					request = u.openConnection();
					request.connect();
					BufferedReader br = new BufferedReader(new InputStreamReader(request.getInputStream()));
					StringBuilder sb = new StringBuilder();
					String line;
					while ((line = br.readLine()) != null) {
						sb.append(line + "\n");
					}
					System.out.println(sb);
					br.close();
				
				} catch (MalformedURLException ex) {
					ex.printStackTrace();
				} catch (IOException ex) {
					ex.printStackTrace();
				} finally {
					if (request != null) {
						try {
							((HttpURLConnection) request).disconnect();
						} catch (Exception ex) {
							ex.printStackTrace();
						}
					}

				}


				
			
				
			}
		} catch (Exception e) {
			e.printStackTrace(); Log.info("dailySchedulingTask/DailySchedular" + e); 
		}
	}
	
	/**
     * Sends a file (in byte[] form) to the given API endpoint
     * and returns the JSON response as a String.
     *
     * @param apiUrl   The endpoint URL (e.g., "http://localhost:8080/api/invoices/process")
     * @param fileBytes The file data in byte array form
     * @param fileName  The file name (will be used in multipart request)
     * @return The JSON response from the API as a String
     * @throws RuntimeException if the API call fails
     */
    private String uploadFileAndGetJsonResponse(String apiUrl, byte[] fileBytes, String fileName) {
        try {
            // Wrap file bytes in a ByteArrayResource
            ByteArrayResource fileResource = new ByteArrayResource(fileBytes) {
                @Override
                public String getFilename() {
                    return fileName; // Important: include filename in multipart
                }
            };

            // Prepare multipart form data
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            body.add("file", fileResource);

            // Add headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            // Combine body + headers
            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

            // Send POST request
            RestTemplate restTemplate = new RestTemplate();
            ResponseEntity<String> response = restTemplate.exchange(
                    apiUrl,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

            // Return response body (JSON as String)
            return response.getBody();

        } catch (Exception e) {
            throw new RuntimeException("Error while calling API: " + e.getMessage(), e);
        }
    }
    
    /**
     * Sends JSON payload to specified URL using a normal RestTemplate.
     *
     * @param url      target URL
     * @param jsonBody JSON string
     * @return response body
     */
    private String forwardJsonToSap(String url, OCRInvoiceDto jsonBody) {
        try {
            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            // Add additional headers if SAP needs them, e.g. Basic Auth, SOAPAction, etc.
            // headers.set("Authorization", "Basic ...");

            HttpEntity<OCRInvoiceDto> request = new HttpEntity<>(jsonBody, headers);

            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, request, String.class);

            return response.getBody();
        } catch (Exception e) {
            throw new RuntimeException("Error sending JSON to SAP: " + e.getMessage(), e);
        }
    }
    
    public static String getOCRDate(String dateString, String format) {
		DateTimeFormatter inputFormatter =
		        DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss z yyyy", Locale.ENGLISH);

		// Target output format
		DateTimeFormatter outputFormatter =
		        DateTimeFormatter.ofPattern("yyyy-MM-dd");

		ZonedDateTime date = ZonedDateTime.parse(dateString, inputFormatter);
		String output = date.format(outputFormatter);
		return output;
	}

    public static String sanitizeAmount(String value) {
        if (value == null) return "0";

        // remove spaces and commas (45,000.0 -> 45000.0)
        value = value.trim().replaceAll(",", "");

        // keep only digits and dot
        value = value.replaceAll("[^0-9.]", "");

        // if multiple dots exist, keep only the first one
        int firstDot = value.indexOf(".");
        if (firstDot != -1) {
            value = value.substring(0, firstDot + 1)
                  + value.substring(firstDot + 1).replace(".", "");
        }

        return value.isEmpty() ? "0" : value;
    }
}
