package com.novelerp.alkyl.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import javax.servlet.http.HttpServletRequest;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.HandlerMapping;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ibm.icu.text.SimpleDateFormat;
import com.novelerp.alkyl.component.SAPVendorDetailsinPortalComponent;
import com.novelerp.alkyl.dao.SAPVendorDetailsinPortalDao;
import com.novelerp.alkyl.dto.SAPVendorDetailsinPortalDto;
import com.novelerp.alkyl.entity.SAPVendorDetailsinPortal;
import com.novelerp.alkyl.service.SAPVendorDetailsinPortalService;
import com.novelerp.alkyl.service.SAPVendorInventoryService;
import com.novelerp.appcontext.dto.UserDto;
import com.novelerp.appcontext.service.ContextService;
import com.novelerp.appcontext.service.impl.AbstractContextServiceImpl;
import com.novelerp.commons.util.CommonUtil;
import com.novelerp.core.dto.CustomResponseDto;
import com.novelerp.core.dto.Errors;

@Controller
@RequestMapping("/rest")
public class SAPVendorDetailsinPortalController {
	
	
	@Autowired
	@Qualifier("jwtUserContext")
	private ContextService contextService;
	
	@Autowired
	private SAPVendorDetailsinPortalComponent vendorComponent;
	
	@Autowired
	private SAPVendorDetailsinPortalService vendorService;
	
	@Autowired
	private SAPVendorDetailsinPortalDao vendorDao;
	
	@Autowired
	private SAPVendorInventoryService vendorservicenew;
	
	
	

//@Scheduled(cron="0 23 * * *")	
//@Scheduled(cron="0 * * ? * *")
//@PostMapping(value = "/saveSAPVendorfromWebservice")
//	public @ResponseBody void saveSAPVendorfromWebservice() {
//		CustomResponseDto resp = new CustomResponseDto();
//			
//			String pattern = "yyyyMMdd";
//	         SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
//	         String todate = simpleDateFormat.format(new Date());
//	         todate="20250117";
//
//					// Create a trust manager that does not validate certificate chains
//					TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {
//						public java.security.cert.X509Certificate[] getAcceptedIssuers() {
//							return null;
//						}
//
//						public void checkClientTrusted(X509Certificate[] certs, String authType) {
//						}
//
//						public void checkServerTrusted(X509Certificate[] certs, String authType) {
//						}
//					} };
//
//					// Install the all-trusting trust manager
//					SSLContext sc = null;
//					try {
//						sc = SSLContext.getInstance("SSL");
//					} catch (NoSuchAlgorithmException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					}
//					try {
//						sc.init(null, trustAllCerts, new java.security.SecureRandom());
//					} catch (KeyManagementException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					}
//					HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
//
//					// Create all-trusting host name verifier
//					HostnameVerifier allHostsValid = new HostnameVerifier() {
//						public boolean verify(String hostname, SSLSession session) {
//							return true;
//						}
//					};
//
//					// Install the all-trusting host verifier
//					HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
//
//				
//					String url="https://172.18.2.29:44300/sap/bc/yweb03_WS_66?sap-client=100&todate="+todate;
//				//	String url="https://172.18.2.36:44300/sap/bc/yweb03_WS_50?sap-client=100&PR_NO="+prNo;
//				
//					System.out.println(url);
//
//					URLConnection request = null;
//					try {
//						URL u = new URL(url);
//						request = u.openConnection();
//						request.connect();
//						BufferedReader br = new BufferedReader(new InputStreamReader(request.getInputStream()));
//						StringBuilder sb = new StringBuilder();
//						String line;
//						while ((line = br.readLine()) != null) {
//							sb.append(line + "\n");
//						}
//						System.out.println(sb);
//						br.close();
//
////						JSONObject obj = new JSONObject(sb.toString());
//						JSONArray obj = new JSONArray(sb.toString());
//						System.out.println(obj);
//							//JSONObject headerArray = obj.getJSONObject("HEADER");
//							
//								ObjectMapper mapper = new ObjectMapper();
//								mapper.configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);
//								mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//
//								SAPVendorDetailsinPortalDto[] dto = mapper.readValue(obj.toString(), SAPVendorDetailsinPortalDto[].class);
//								boolean isVendorCreated = false;								
//								for (SAPVendorDetailsinPortalDto dtos : dto) {
//								
//									isVendorCreated = vendorComponent.saveVendorFromSAP(dtos);
//								}
//					
//					} catch (MalformedURLException ex) {
//						ex.printStackTrace();
//					} catch (IOException ex) {
//						ex.printStackTrace();
//					} finally {
//						if (request != null) {
//							try {
//								((HttpURLConnection) request).disconnect();
//							} catch (Exception ex) {
//								ex.printStackTrace();
//							}
//						}
//
//					}
//
//	
//
//	}


@Scheduled(cron="0 23 * * * ?")
@PostMapping(value = "/saveSAPVendorfromws")
	public @ResponseBody void saveSAPVendorfromws() {
		CustomResponseDto resp = new CustomResponseDto();
			
			String pattern = "yyyyMMdd";
	         SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
	         String todate = simpleDateFormat.format(new Date());
	         //todate="20250117";

					// Create a trust manager that does not validate certificate chains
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

				
				//	String url="https://172.18.2.29:44300/sap/bc/yweb03_WS_66?sap-client=100&todate="+todate;
					String url="https://172.18.2.36:44300/sap/bc/yweb03_WS_66?sap-client=100&todate="+todate;
				
					System.out.println(url);

					URLConnection request = null;
					try {
						URL u = new URL(url);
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

//						JSONObject obj = new JSONObject(sb.toString());
						JSONArray obj = new JSONArray(sb.toString());
						System.out.println(obj);
							
								ObjectMapper mapper = new ObjectMapper();
								mapper.configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);
								mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

								SAPVendorDetailsinPortal[] dto = mapper.readValue(obj.toString(), SAPVendorDetailsinPortal[].class);	
								
								for (SAPVendorDetailsinPortal dtos : dto) {
									
									vendorservicenew.saveVendor(dtos);
									
								}

					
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

	
	
	@PostMapping(value = "/getVendorName")
	public @ResponseBody CustomResponseDto getVendorName() {
		CustomResponseDto resp = new CustomResponseDto();
		
		String role =contextService.getDefaultRole().getValue();
		List<SAPVendorDetailsinPortalDto> vendorData = new ArrayList<>();
	
//		vendorData = vendorService.findDtos("getvendorByName", null);
		vendorData = vendorDao.getvendorByName();
		resp = new CustomResponseDto("vendorDataList", vendorData);
		resp.addObject("role", role);
						
		return resp;

	}


	@PostMapping(value = "/getVendorAddressByName/{vendorCode}/{vendorName}/**")
	public @ResponseBody CustomResponseDto getVendorAddressByName(@PathVariable("vendorCode") String vendorCode,@PathVariable("vendorName") String vendorName,HttpServletRequest request) {
		CustomResponseDto resp = new CustomResponseDto();
		
		String role =contextService.getDefaultRole().getValue();

		final String path =request.getAttribute(HandlerMapping.PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE).toString();
		 final String bestMatchingPattern =request.getAttribute(HandlerMapping.BEST_MATCHING_PATTERN_ATTRIBUTE).toString();

		    String arguments = new AntPathMatcher().extractPathWithinPattern(bestMatchingPattern, path);

		    if (null != arguments && !arguments.isEmpty()) {
		    	vendorName = vendorName + '/' + arguments;
		    } else {
		    	vendorName = vendorName;
		    }
		
		    Map<String, Object> params = new HashMap<String, Object>();
		    params.put("vendorName", vendorName);
		    params.put("vendorCode", vendorCode);
		
		List<SAPVendorDetailsinPortalDto> vendorData=vendorService.findDtos("getvendorAddressByName", params);

//		vendorData = vendorService.findDtos("getvendorByName", null);
		//vendorData = vendorDao.getvendorAddressByName(vendorName);
		resp = new CustomResponseDto("vendorData", vendorData);
		resp.addObject("role", role);
						
		return resp;

	}

	
}
