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

import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ibm.icu.text.SimpleDateFormat;
import com.novelerp.alkyl.component.AnnexureComponent;
import com.novelerp.alkyl.dao.VendorEnquiryDao;
import com.novelerp.alkyl.dto.AnnexureDto;
import com.novelerp.alkyl.dto.BidderFilterDto;
import com.novelerp.alkyl.dto.EnquiryDto;
import com.novelerp.alkyl.dto.PRDto;
import com.novelerp.alkyl.dto.PRLineDto;
import com.novelerp.alkyl.dto.PraposedReasonDto;
import com.novelerp.alkyl.dto.QcfFilterDto;
import com.novelerp.alkyl.service.AnnexureService;
import com.novelerp.alkyl.service.PRLineService;
import com.novelerp.alkyl.service.PRService;
import com.novelerp.alkyl.service.VendorEnquiryService;
import com.novelerp.core.dto.ResponseDto;
import com.novelerp.appbase.master.service.EnquiryService;
import com.novelerp.appbase.master.service.ReferenceListService;
import com.novelerp.appbase.util.AppBaseConstant;
import com.novelerp.appcontext.dto.BPartnerDto;
import com.novelerp.appcontext.service.ContextService;
import com.novelerp.appcontext.service.impl.AbstractContextServiceImpl;
import com.novelerp.commons.util.CommonUtil;
import com.novelerp.core.dto.CustomResponseDto;
import com.novelerp.core.exception.CustomException;
import com.novelerp.core.util.CoreReferenceConstants;
import com.novelerp.core.util.DateUtil;
import com.novelerp.eat.dto.BidderDto;
import com.novelerp.eat.dto.ItemBidDto;
import com.novelerp.eat.dto.PriceBidDto;
import com.novelerp.eat.dto.WinnerSelectionDto;
import com.novelerp.eat.service.BidderService;
import com.novelerp.eat.service.ItemBidService;
import com.novelerp.eat.service.PriceBidService;
import com.sap.document.sap.rfc.functions.ZQCFAnnexureClient;
import com.sap.document.sap.rfc.functions.ZQCFRFQLINE_Type;
import com.sap.document.sap.rfc.functions.ZQCFVENDOR_Type;
import com.sap.document.sap.rfc.functions.ZRFQSAP_Type;

import net.sf.jasperreports.components.barbecue.BarcodeProviders.NW7Provider;

@Controller
@RequestMapping(value = "/rest")
public class QCFController {

	private Logger log = LoggerFactory.getLogger(getClass());
	@Autowired
	private PRLineService prLineService;

	@Autowired
	private PriceBidService priceBidService;

	@Autowired
	private ReferenceListService refListService;

	@Autowired
	@Qualifier("jwtUserContext")
	private ContextService contextService;

	@Autowired
	private PRService prService;

	@Autowired
	private BidderService bidderService;

	@Autowired
	private AnnexureService annexureService;
	
	@Autowired
	private VendorEnquiryService vendorEnquiryService;
	
	@Autowired
	private ZQCFAnnexureClient webclient;
	
	@Autowired
	private ItemBidService itemBidService;
	
	@Autowired
	private VendorEnquiryDao vendorEnquiryDao;
	
	@Autowired
	private EnquiryService enquiryService;

	/*
	 * @Autowired private WinnerSelectionService winnerSelectionService;
	 */

	/*
	 * @Autowired private PraposedReasonService praposedReasonService;
	 */

	@Autowired
	private AnnexureComponent annexureComponent;

	@PostMapping(value = "/getQcfPR")
	public @ResponseBody CustomResponseDto getQcfPR() {
		CustomResponseDto resp = null;
		List<PRDto> prList = new ArrayList<PRDto>();
		List<EnquiryDto> enquiryList = new ArrayList<EnquiryDto>();
		String role = null;
		BPartnerDto partner = null;
		Map<String, String> prStatusList = refListService.getReferenceListMap(CoreReferenceConstants.PR_STATUS);

		if (contextService != null && contextService.getDefaultRole() != null
				&& !CommonUtil.isStringEmpty(contextService.getDefaultRole().getValue())) {
			role = contextService.getDefaultRole().getValue();
			partner = contextService.getPartner();
		}
		if (AppBaseConstant.ROLE_PURCHASE_MANAGER_ADMIN.equals(role)
				|| AppBaseConstant.ROLE_GENERAL_MANAGER_ADMIN.equals(role)
				|| AppBaseConstant.ROLE_EXECUTIVE_MANAGER_ADMIN.equals(role)) {
			List<AnnexureDto> annexureDtos = annexureService.getPrForQcf(role);
			for(AnnexureDto annexure:annexureDtos){
				enquiryList.add(annexure.getEnquiry());
			}
		}else{
			/*prList = prService.findDtos("getPR", null);*/
			 Map<String , Object> params = new HashMap<String, Object>();
	           /* params.put("currentDate",new Date());*/
//			enquiryList=vendorEnquiryService.findDtos("getEnquiryForQCF", params);
			 
			 enquiryList=vendorEnquiryDao.getBidEnqDetails();
		}
		/*
		 * List<UserDto> buyerList=userService.findDtos("getUserListByRole",
		 * AbstractContextServiceImpl.getParamMap("value",
		 * AppBaseConstant.ROLE_BUYER_ADMIN));
		 * 
		 * List<UserDto> technicalList=userService.findDtos("getUserListByRole",
		 * AbstractContextServiceImpl.getParamMap("value",
		 * AppBaseConstant.ROLE_TECHNICAL_ADMIN));
		 */

		Map<String, String> priorityList = refListService.getReferenceListMap(CoreReferenceConstants.PRIORITY);

		Map<String, String> proposedReasonList = refListService
				.getReferenceListMap(CoreReferenceConstants.PRIORITY_REASON);

		/*resp = new CustomResponseDto("prList", prList);*/
		resp = new CustomResponseDto("prStatusList", prStatusList);
		resp.addObject("role", role);
		resp.addObject("partner", partner);
		/*
		 * resp.addObject("buyerList", buyerList);
		 * resp.addObject("technicalList", technicalList);
		 */
		resp.addObject("priorityList", priorityList);
		resp.addObject("proposedReasonList", proposedReasonList);
		resp.addObject("enquiryList", enquiryList);

		return resp;
	}
	
	
	
	@PostMapping(value = "/getQcfPRbyFilter")
	public @ResponseBody CustomResponseDto getQcfPRbyFilter(@RequestBody QcfFilterDto dto) {
		CustomResponseDto resp = null;
		
		List<EnquiryDto> enquiryList = new ArrayList<EnquiryDto>();
		
			/*prList = prService.findDtos("getPR", null);*/
			 Map<String , Object> params = new HashMap<String, Object>();
	         
			// enquiryList=vendorEnquiryDao.getBidEnqDetails();
			  enquiryList=enquiryService.getQCFByFilter(dto);
			  resp=new CustomResponseDto("enquiryList", enquiryList);

		return resp;
	}
	
//	@PostMapping(value="/getQCFByFilter")
//	public @ResponseBody CustomResponseDto getBidderByFilter(@RequestBody QcfFilterDto dto) {
//		CustomResponseDto resp = null;
//		List<EnquiryDto> enquiryList=enquiryService.getQCFByFilter(dto);
//		resp=new CustomResponseDto("enquiryList", enquiryList);
//	
//		return resp;
//		
//	}


	@PostMapping(value = "/getQCF/{prId}")
	public @ResponseBody CustomResponseDto getQCF(@PathVariable("prId") Long prId) {

		CustomResponseDto resp = null;
		String role = null;
		BPartnerDto partner = null;
		Map<String, Object> params = AbstractContextServiceImpl.getParamMap("prId", prId);

		if (contextService != null && contextService.getDefaultRole() != null
				&& !CommonUtil.isStringEmpty(contextService.getDefaultRole().getValue())) {
			role = contextService.getDefaultRole().getValue();
			partner = contextService.getPartner();
		}

		List<PriceBidDto> priceBidList = priceBidService.findDtos("getPriceBidByPrId", params);
//		List<BidderDto> bidderList = bidderService.findDtos("getBidderByPrId", params);
		List<BidderDto> bidderList = bidderService.findDtos("getBidderByPrIdforPR", params);
		List<PRLineDto> prLineList = getPRLIneByItemBid(bidderList.get(0));

		List<WinnerSelectionDto> winnerSelectionList = null;
		List<PraposedReasonDto> proposedReasonList = null;

		AnnexureDto annexureDto = annexureService.findDto("getAnnexureByPrId", params);

		if (annexureDto != null) {
			/*
			 * winnerSelectionList=winnerSelectionService.findDtos(
			 * "getWinnerSelectionByAnnexureId",
			 * AbstractContextServiceImpl.getParamMap("annexureId",
			 * annexureDto.getAnnexureId()));
			 */
			winnerSelectionList = annexureComponent.getWinnerSelectionByAnnexureId(annexureDto.getAnnexureId());
			proposedReasonList = annexureComponent.getProposedReasonByAnnexureId(annexureDto.getAnnexureId());
			/*
			 * proposedReasonList=praposedReasonService.findDtos(
			 * "getProposedReasonByAnnexureId",
			 * AbstractContextServiceImpl.getParamMap("annexureId",
			 * annexureDto.getAnnexureId()));
			 */
		}

 
//		try {
//                 CustomResponseDto getRFQnoFromSAP=getRFQnoFromSAP(bidderList);
//		}catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			
//		}

//		try {
//			webclient.GenerateRFQFromSAP(annexureDto.getAnnexureId());
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			
//		}

		resp = new CustomResponseDto("priceBidList", priceBidList);
		resp.addObject("bidderList", bidderList);
		resp.addObject("prLineList", prLineList);

		resp.addObject("annexureDto", annexureDto);
		resp.addObject("winnerSelectionList", winnerSelectionList);
		resp.addObject("praposedReasonList", proposedReasonList);

		resp.addObject("role", role);
		resp.addObject("partner", partner);

		return resp;
	}
	
	
	public ResponseDto getRFQnoFromSAP(List<BidderDto> bidderList) {
		
		ResponseDto resp = new ResponseDto();
		Map<String, Object> jsonlist = new HashMap<String, Object>();
		 JSONArray vendor=new JSONArray();
		 
		 String pattern = "yyyyMMdd";
         SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
		 
		for(BidderDto bidder:bidderList) {
			Map<String, Object> param = AbstractContextServiceImpl.getParamMap("bidderId", bidder.getBidderId());
				List<PriceBidDto> priceBid=priceBidService.findDtos("getPriceBidByBidderIdRfq", param);

				 ArrayList<Object> newjsonlist = new ArrayList<>();
				for(PriceBidDto price:priceBid) {
			    	  Map<String, Object> rfqlist = new HashMap<String, Object>();
			    	  String deliveryDate = simpleDateFormat.format(price.getDeliveryDate());
			    	      rfqlist.put("MATERIAL", price.getItemBid().getPrLine().getMaterialCode());
			 	          rfqlist.put("PLANT", price.getItemBid().getPrLine().getPlant());
			 	          rfqlist.put("NET_PRICE", String.valueOf((price.getNetRate()+ price.getCompleteOther())/price.getItemBid().getQuantity()));
			              rfqlist.put("DELIV_DATE", deliveryDate);
			              jsonlist.put("PUR_GROUP", price.getItemBid().getPrLine().getBuyer().getPurchaseGroup());
			              jsonlist.put("DOC_TYPE", price.getItemBid().getPrLine().getPr().getDocType());
			              rfqlist.put("lineitemNo", price.getItemBid().getLineNumber());
			              rfqlist.put("QUANTITY", price.getItemBid().getPrLine().getQuantity());
			              newjsonlist.add(rfqlist);
				}

				String enqStartdate = simpleDateFormat.format(bidder.getEnquiry().getCreated());
				String enqEnddate = simpleDateFormat.format(bidder.getEnquiry().getBidEndDate());
			 jsonlist.put("rfqline", newjsonlist);
			 jsonlist.put("VENDOR", bidder.getPartner().getVendorSapCode());
			 jsonlist.put("CO_CODE", "1000");	
			 jsonlist.put("PURCH_ORG", "1000");	 
			 jsonlist.put("VPER_START", enqStartdate);
			 jsonlist.put("VPER_END", enqEnddate);
			 jsonlist.put("QUOT_DEAD",enqEnddate);
			 jsonlist.put("INCOTERMS1", bidder.getIncoTerms());
			 jsonlist.put("INCOTERMS2", bidder.getVendorIncoDescription());
			 vendor.put(jsonlist);
			
		}
	
		
		try {
			if(null != vendor ){
				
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
				
			//	String url="https://172.18.2.29:44300/sap/bc/yweb03_WS_62?sap-client=100&JSON="+vendor;
				String url="https://172.18.2.36:44300/sap/bc/yweb03_WS_62?sap-client=100&JSON="+vendor;
				 URLConnection request=null;   
				try {
//					URL u = new URL(url);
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
					JSONArray obj = new JSONArray(sb.toString());
				//	JSONObject obj = new JSONObject(sb.toString());
					{
						for (int l = 0; l < obj.length(); l++) {
							JSONObject rfqobject = obj.getJSONObject(l);
						String rfqNo = rfqobject.getString("RFQ_NO");
						String vendorCode = rfqobject.getString("VENDOR_CODE");
						String Doctype = rfqobject.getString("DOC_TYPE");
						
						
						if(!rfqNo.equals("")) {
						for(BidderDto bidderrfq:bidderList) {
							
							if(bidderrfq.getPartner().getVendorSapCode().equals(vendorCode)) {
								
								Map<String, Object> param = AbstractContextServiceImpl.getParamMap("saprfqno", rfqNo);
								param.put("isrfqnogenerated", "Y");
							int	result = bidderService.updateByJpql(param,AbstractContextServiceImpl.getParamMap("bidderId", bidderrfq.getBidderId()));
									resp.setMessage("RFQ " +rfqNo + " Generated Successfully" );
									resp.setHasError(false);
								
							}
						}
						}else {
							resp.setMessage("RFQ Generation Failed for "+vendorCode);
							resp.setHasError(true);
							
						}
						}
					}
					
			        } catch (MalformedURLException ex) {
			            ex.printStackTrace();
			            resp.setMessage("RFQ Generation Failed");
						resp.setHasError(true);
			        } catch (IOException ex) {
			            ex.printStackTrace();
			            resp.setMessage("RFQ Generation Failed");
						resp.setHasError(true);
			        }
				finally {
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
			e.printStackTrace();
			try {
				throw e;
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		
		

		return resp;
		
		
	}

	@PostMapping(value = "/generateQCF/{prId}")
	public @ResponseBody CustomResponseDto generateQCF(@PathVariable("prId") Long prId) {

		try {
			prService.generateQCF(prId);
			return new CustomResponseDto(true, "QCF Generated Successfully");
		} catch (Exception e) {
			log.info("ERROR", e);
			return new CustomResponseDto(true, e.getMessage());
		}

	}
	
	
	@PostMapping(value = "/generateRFQfromSAP/{prId}")
	public @ResponseBody CustomResponseDto generateRFQfromSAP(@PathVariable("prId") Long prId) {

		try {
			Map<String, Object> params = AbstractContextServiceImpl.getParamMap("prId", prId);
			List<BidderDto> bidderList = bidderService.findDtos("getBidderBybidId", params);

                ResponseDto getRFQnoFromSAP=getRFQnoFromSAP(bidderList);
                if(getRFQnoFromSAP.isHasError()) {
                	 CustomResponseDto resp = new CustomResponseDto();
                	 resp.setSuccess(false);
                	 resp.setMessage(getRFQnoFromSAP.getMessage());
                	 return resp;
                	
                	 }
                
                return new CustomResponseDto(true, getRFQnoFromSAP.getMessage());

		} catch (Exception e) {
			log.info("ERROR", e);
			return new CustomResponseDto(true, e.getMessage());
		}

	}

	@PostMapping(value = "/getQCFReport/{prId}")
	public @ResponseBody CustomResponseDto getQCFReport(@PathVariable("prId") Long prId) {

		try {
			return new CustomResponseDto("reportList", prService.getQCFReport(prId));
		} catch (Exception e) {
			log.info("ERROR", e);
			return new CustomResponseDto(true, e.getMessage());
		}

	}

	public List<PRLineDto> getPRLIneByItemBid(BidderDto dto){
		List<PRLineDto> prLineList = new ArrayList<>();
		for(ItemBidDto itemDto:dto.getItemBidList()){
			if(null!=itemDto.getPrLine())
			prLineList.add(itemDto.getPrLine());
		}
		return prLineList;
		
	}
	@PostMapping(value = "/getQCFForApproval/{prId}")
	public @ResponseBody CustomResponseDto getQCFForApproval(@PathVariable("prId") Long prId) {

		CustomResponseDto resp = null;
		String role = null;
		BPartnerDto partner = null;
		Map<String, Object> params = AbstractContextServiceImpl.getParamMap("prId", prId);

		if (contextService != null && contextService.getDefaultRole() != null
				&& !CommonUtil.isStringEmpty(contextService.getDefaultRole().getValue())) {
			role = contextService.getDefaultRole().getValue();
			partner = contextService.getPartner();
		}

		List<PriceBidDto> priceBidList = priceBidService.findDtos("getPriceBidByPrId", params);
		List<BidderDto> bidderList = bidderService.findDtos("getBidderByPrId", params);
		List<PRLineDto> prLineList = getPRLIneByItemBid(bidderList.get(0));

		List<WinnerSelectionDto> winnerSelectionList = null;
		List<PraposedReasonDto> proposedReasonList = null;

		AnnexureDto annexureDto = annexureService.findDto("getAnnexureByPrId", params);

		if (annexureDto != null) {
			/*
			 * winnerSelectionList=winnerSelectionService.findDtos(
			 * "getWinnerSelectionByAnnexureId",
			 * AbstractContextServiceImpl.getParamMap("annexureId",
			 * annexureDto.getAnnexureId()));
			 */
			winnerSelectionList = annexureComponent.getWinnerSelectionByAnnexureId(annexureDto.getAnnexureId());
			proposedReasonList = annexureComponent.getProposedReasonByAnnexureId(annexureDto.getAnnexureId());
			/*
			 * proposedReasonList=praposedReasonService.findDtos(
			 * "getProposedReasonByAnnexureId",
			 * AbstractContextServiceImpl.getParamMap("annexureId",
			 * annexureDto.getAnnexureId()));
			 */
		}

		resp = new CustomResponseDto("priceBidList", priceBidList);
		resp.addObject("bidderList", bidderList);
		resp.addObject("prLineList", prLineList);

		resp.addObject("annexureDto", annexureDto);
		resp.addObject("winnerSelectionList", winnerSelectionList);
		resp.addObject("praposedReasonList", proposedReasonList);

		resp.addObject("role", role);
		resp.addObject("partner", partner);

		return resp;
	}
	
	

}
