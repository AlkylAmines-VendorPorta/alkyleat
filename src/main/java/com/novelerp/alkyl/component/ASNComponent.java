package com.novelerp.alkyl.component;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.annotation.JsonTypeInfo.As;
import com.novelerp.alkyl.dto.AdvancePaymentDto;
import com.novelerp.alkyl.dto.AdvanceShipmentNoticeDto;
import com.novelerp.alkyl.dto.PurchaseOrderLineDto;
import com.novelerp.alkyl.service.AdvanceShipmentNoticeService;
import com.novelerp.alkyl.service.PurchaseOrderLineService;
import com.novelerp.appbase.master.dto.MailTemplateDto;
import com.novelerp.appbase.master.service.MailTemplateService;
import com.novelerp.appbase.util.AppBaseConstant;
import com.novelerp.appcontext.dto.UserDetailsDto;
import com.novelerp.appcontext.dto.UserDto;
import com.novelerp.appcontext.service.UserDetailsService;
import com.novelerp.appcontext.service.UserService;
import com.novelerp.appcontext.service.impl.AbstractContextServiceImpl;
import com.novelerp.commons.util.CommonUtil;
import com.novelerp.core.dto.CustomResponseDto;
import com.novelerp.core.dto.MailDto;
import com.novelerp.core.service.MailService;
import com.novelerp.core.util.DateUtil;
import com.novelerp.eat.dto.BidderDto;
import com.novelerp.eat.dto.ItemBidDto;

@Component
public class ASNComponent {

	@Autowired
	private AdvanceShipmentNoticeService asnService;

	@Autowired
	private UserService userService;

	@Autowired
	private MailTemplateService mailTemplateService;

	@Autowired
	private MailService mailService;
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@Autowired
	private PurchaseOrderLineService poLineService;

	public AdvanceShipmentNoticeDto updateGateEntry(AdvanceShipmentNoticeDto asnDto) {
		AdvanceShipmentNoticeDto oldDto = asnService.findDto("getASNByASNId",
				AbstractContextServiceImpl.getParamMap("asnId", asnDto.getAdvanceShipmentNoticeId()));
		setGateEntryFieldsToOldDto(oldDto, asnDto);
		return asnService.updateDto(oldDto);
	}

	private void setGateEntryFieldsToOldDto(AdvanceShipmentNoticeDto oldDto, AdvanceShipmentNoticeDto newDto) {
		oldDto.setNameOfDriver(newDto.getNameOfDriver());
		oldDto.setMobileNumber(newDto.getMobileNumber());
		oldDto.setPhotoIdProof(newDto.getPhotoIdProof());
		oldDto.setPhotoIdProofAtt(newDto.getPhotoIdProofAtt());
		oldDto.setIsReported("Y");
		oldDto.setReportedDate(new Date());
		oldDto.setStatus(AppBaseConstant.ASN_STATUS_REPORTED);
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
	public Integer getNewASNNumber(String plant) {
		return asnService.getNewASNNumber(plant);
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
	public String getNewServiceSheetNumber() {
		return asnService.getNewServiceSheetNumber();
	}

	@Transactional(propagation = Propagation.REQUIRES_NEW, readOnly = true)
	public AdvanceShipmentNoticeDto getASN(Long asnId) {
		return asnService.findDto("getASNByASNId", AbstractContextServiceImpl.getParamMap("asnId", asnId));
	}

	public void sendMainOnAsnCreation(AdvanceShipmentNoticeDto asn) {
		try {

			AdvanceShipmentNoticeDto asnDto = asnService.findDto("getAsnAndPartnerByASNId",
					AbstractContextServiceImpl.getParamMap("asnId", asn.getAdvanceShipmentNoticeId()));
			/*UserDto user = userService.findDto("getUserBYUserName",
					AbstractContextServiceImpl.getParamMap("username", asnDto.getPo().getPartner().getVendorSapCode()));*/
			List<UserDetailsDto> userDetail=userDetailsService.findDtos("getVendorUserForPOActivity", AbstractContextServiceImpl.getParamMap("partnerId", asnDto.getPo().getPartner().getbPartnerId()));
		//	UserDto reqBy = asnDto.getPo().getReqby();
			MailTemplateDto mailTemplate = mailTemplateService
					.getMailTemplateFromTemplateType(AppBaseConstant.ASN_CREATED_TEMPLATE);
			if (mailTemplate != null && asnDto != null && asnDto.getPo() != null) {
				// Map<String, Object> params =
				// AbstractContextServiceImpl.getParamMap("plant",
				// asnDto.getPo().getPoLineList().get(0).getPlant());
				// params.put("roleValue",
				// AppBaseConstant.ROLE_COMMERCIAL_ADMIN);
				// UserDto commercial =
				// userService.findDto("getUserByRoleAndPlant", params);
				Map<String, Object> map = new HashMap<>();
				String subject = mailTemplate.getSubject();
				subject = subject.replace("@ASN_Number@", asn.getAdvanceShipmentNoticeNo().toString());
				subject = subject.replace("@PO_Number@", asn.getPo().getPurchaseOrderNumber().toString());
				mailTemplate.setSubject(subject);
				map.put("@PO_Number@", asn.getPo().getPurchaseOrderNumber().toString());
				map.put("@ASN_Number@", asn.getAdvanceShipmentNoticeNo().toString());
				map.put("@PO_Date@",  DateUtil.getDateString(asnDto.getPo().getDate(),DateUtil.DEFAUT_MAIL_FORMAT));
				map.put("@VENDOR_NAME@",asnDto.getPo().getPartner().getName());

				List<String> toEmailIds = new ArrayList<>();
				for(UserDetailsDto userDetails:userDetail){
				toEmailIds.add(userDetails.getEmail());
				}

				List<String> ccEmailIds = new ArrayList<>();
			//	ccEmailIds.add(reqBy.getEmail());
				
				
				// ccEmailIds.add(AppBaseConstant.PURCHASE_TEAM);
				// if (commercial != null) {
				// ccEmailIds.add(commercial.getEmail());
				// }

			//	mailService.sentMailByTemplateAsync(mailTemplate, map, toEmailIds, ccEmailIds, true);
				mailService.sentMailByTemplateAsync(mailTemplate, map, toEmailIds, ccEmailIds, true);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void commonSSNMail(AdvanceShipmentNoticeDto asn, String ssnCreated1Mail, boolean isVendor,
			boolean isRequestedBy, boolean isInvoice) {
		AdvanceShipmentNoticeDto asnDto = asnService.findDto("getAsnAndPartnerByASNId",
				AbstractContextServiceImpl.getParamMap("asnId", asn.getAdvanceShipmentNoticeId()));
		Map<String, Object> map = new HashMap<>();
		UserDto user = null;
		List<UserDetailsDto> userDetail=null;
		List<UserDetailsDto> accUserDetails=null;
		if (isVendor) {
			/*user = userService.findDto("getUserBYUserName",
					AbstractContextServiceImpl.getParamMap("username", asnDto.getPo().getPartner().getVendorSapCode()));*/
			 userDetail=userDetailsService.findDtos("getVendorUserForPOActivity", AbstractContextServiceImpl.getParamMap("partnerId", asnDto.getPo().getPartner().getbPartnerId()));
			 accUserDetails=userDetailsService.findDtos("getVendorUserForAccActivity", AbstractContextServiceImpl.getParamMap("partnerId", asnDto.getPo().getPartner().getbPartnerId()));
		} else {
			user = asnDto.getPo().getReqby();
		}
		MailTemplateDto mailTemplate = mailTemplateService.getMailTemplateFromTemplateType(ssnCreated1Mail);
		String subject = mailTemplate.getSubject();
		subject = subject.replace("@SSN_Number@", asnDto.getServiceSheetNo());
		subject = subject.replace("@PO_Number@", asnDto.getPo().getPurchaseOrderNumber());
		mailTemplate.setSubject(subject);
		UserDto reqBy = null;
		if (isVendor) {
			reqBy = asnDto.getPo().getReqby();
			map.put("@SSN_Number@", asnDto.getServiceSheetNo());
			map.put("@PO_Number@", asnDto.getPo().getPurchaseOrderNumber());
			map.put("@VENDOR_NAME@", asnDto.getPo().getPartner().getName());
			/*map.put("@PO_Date@", asnDto.getPo().getDate() == null ? "" : asnDto.getPo().getDate().toString());*/
			map.put("@PO_Date@", DateUtil.getDateString(asnDto.getPo().getDate(),DateUtil.DEFAUT_MAIL_FORMAT));
			map.put("@REQUESTED_BY@", reqBy.getName() == null ? "" : reqBy.getName());
		} else if (isRequestedBy) {
			reqBy = userService.findDto("getUserBYUserName",
					AbstractContextServiceImpl.getParamMap("username", asnDto.getPo().getPartner().getVendorSapCode()));
			map.put("@SSN_Number@", asnDto.getServiceSheetNo());
			/*map.put("@VENDOR_NAME@", CommonUtil.isStringEmpty(reqBy.getName()) ? "" : reqBy.getName());*/
			map.put("@VENDOR_NAME@", asnDto.getPo().getPartner().getName());
			map.put("@PO_Number@", asnDto.getPo().getPurchaseOrderNumber());
			map.put("@REQUESTED_BY@", CommonUtil.isStringEmpty(user.getName()) ? "" : user.getName());
			map.put("@PO_Date@",  DateUtil.getDateString(asnDto.getPo().getDate(),DateUtil.DEFAUT_MAIL_FORMAT));
		} else if (isVendor && isRequestedBy) {
			map.put("@SSN_Number@", asnDto.getServiceSheetNo());
			map.put("@PO_Number@", asnDto.getPo().getPurchaseOrderNumber());
			map.put("@VENDOR_NAME@", asnDto.getPo().getPartner().getName());
			map.put("@PO_Date@",  DateUtil.getDateString(asnDto.getPo().getDate(),DateUtil.DEFAUT_MAIL_FORMAT));
			reqBy = asnDto.getPo().getReqby();
		}

		if (mailTemplate != null && asnDto != null && asnDto.getPo() != null) {
			/*
			 * Map<String, Object> params =
			 * AbstractContextServiceImpl.getParamMap("plant",
			 * asnDto.getPo().getPoLineList().get(0).getPlant());
			 * params.put("roleValue", AppBaseConstant.ROLE_COMMERCIAL_ADMIN);
			 */
			/*
			 * UserDto commercial = userService.findDto("getUserByRoleAndPlant",
			 * params);
			 */

			List<String> toEmailIds = new ArrayList<>();
			if (isInvoice && isRequestedBy) {
				toEmailIds.add(asnDto.getPo().getReqby().getEmail());
			}
			if(!isInvoice && isVendor ){
					for(UserDetailsDto userDetails:userDetail){
						toEmailIds.add(userDetails.getEmail());
					}
				}
			if(!isInvoice && isRequestedBy ){
						toEmailIds.add(asnDto.getPo().getReqby().getEmail());
					}
				
			if(isInvoice && isVendor ){
					for(UserDetailsDto userDetails:accUserDetails){
						toEmailIds.add(userDetails.getEmail());
					}
				}
				
		
			List<String> ccEmailIds = new ArrayList<>();
			if (isVendor && isRequestedBy) {
				ccEmailIds.add(reqBy.getEmail());
			}
			/*
			 * if (commercial != null) { ccEmailIds.add(commercial.getEmail());
			 * }
			 */

			mailService.sentMailByTemplateAsync(mailTemplate, map, toEmailIds, ccEmailIds, true);
		}
	}

	public void sendMainOnGateEntry(AdvanceShipmentNoticeDto asn) {
		try {
			sendMainOnAsnCreation(asn);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void sendMainOnSubmitServiceSheet(AdvanceShipmentNoticeDto asn) {
		commonSSNMail(asn, AppBaseConstant.SSN_CREATED_1_MAIL_TEMPLATE, true, false, false);
		commonSSNMail(asn, AppBaseConstant.SSN_CREATED_2_MAIL_TEMPLATE, false, true, false);
	}

	public void sendMailOnApproveServiceSheet(AdvanceShipmentNoticeDto asn) {
		commonSSNMail(asn, AppBaseConstant.SSN_APPROVED_TEMPLATE, true, true, false);
	}

	public void sendMailOnProceedBillBooking(AdvanceShipmentNoticeDto asn) {
		commonSSNMail(asn, AppBaseConstant.INVOICE_SUBMITTED_TEMPLATE1, true, false, true);
		commonSSNMail(asn, AppBaseConstant.INVOICE_SUBMITTED_TEMPLATE2, false, true, true);
	}
	
	//public void sendASNCreationReminderMail(String PoNo,String Invoice,String IDate,String toEmail,String poreqby,String poemail) {
		
	public void sendASNCreationReminderMail(String PoNo,String Invoice,String IDate,String toEmail,String poemail) {
		try {
			MailTemplateDto mailTemplate = mailTemplateService
					.getMailTemplateFromTemplateType(AppBaseConstant.ASN_CREATE_REMINDER);
			if (mailTemplate != null && PoNo != null && Invoice != null) {
				Map<String, Object> map = new HashMap<>();
				String subject = mailTemplate.getSubject();
				subject = subject.replace("@pono@", PoNo);
				subject = subject.replace("@invoice@", Invoice);
				mailTemplate.setSubject(subject);
				map.put("@pono@",PoNo);
				map.put("@invoice@", Invoice);
				map.put("@date@",  IDate);
				
				List<String> toEmailIds = new ArrayList<>();
				toEmailIds.add(toEmail);
				
				

				List<String> ccEmailIds = new ArrayList<>();
			//	ccEmailIds.add(poreqby);
				//ccEmailIds.add(pocreatedby);
				ccEmailIds.add(poemail);
				// ccEmailIds.add(AppBaseConstant.PURCHASE_TEAM);
				// if (commercial != null) {
				// ccEmailIds.add(commercial.getEmail());
				

				mailService.sentMailByTemplateAsync(mailTemplate, map, toEmailIds, ccEmailIds, true);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

//	public CustomResponseDto sendMailOnServiceSheetApproval(Long asnId) {
//		CustomResponseDto resp=new CustomResponseDto();
//		try {
//			
//			
//			MailTemplateDto mailTemplate = mailTemplateService.getMailTemplateFromTemplateType(AppBaseConstant.SSN_APPROVED_TEMPLATE);
//			
//			AdvanceShipmentNoticeDto asnDetails = asnService.findDto("getASNDetailsByASNId",AbstractContextServiceImpl.getParamMap("asnId", asnId));
//			
//			PurchaseOrderLineDto poLineData = poLineService.findDto("getPOLineByPONumber",AbstractContextServiceImpl.getParamMap("poId", asnDetails.getPo().getPurchaseOrderId()));
//			
//			if (mailTemplate != null) {
//				Map<String, Object> map = new HashMap<>();
//				String subject = mailTemplate.getSubject();
//
//				subject = subject.replace("@SSN_Number@", asnDetails.getServiceSheetNo());
//				subject=  subject.replace("@PO_Number@", asnDetails.getPo().getPurchaseOrderNumber());
//				mailTemplate.setSubject(subject);                                                                                                                                                                                                                                             
//				map.put("@VENDOR_NAME@",asnDetails.getCreatedBy().getName());
//				map.put("@SSN_Number@", asnDetails.getServiceSheetNo());
//				map.put("@PO_Number@", asnDetails.getPo().getPurchaseOrderNumber());
//				map.put("@approverName@", asnDetails.getSsnApprovedBy().getName());
//				
//				
////				 if (asnDetails.getInvoice() != null) {
////				        try {
////				            String filePath = asnDetails.getInvoice().getPath();     // Full path to file
////				            String fileName = asnDetails.getInvoice().getFileName();     // File name to use in email
////
////				            mailTemplate.setFileName(fileName);
////				            mailTemplate.setFilePath(filePath);
////				          
////				        } catch (Exception e) {
////				        	e.printStackTrace();
//////				            log.error("Unable to attach invoice: " + e.getMessage(), e);
////				        }
////				    }
//				
//				
//				List<String> toEmailIds = new ArrayList<>();
//				toEmailIds.add(asnDetails.getCreatedBy().getEmail());
//				
////				if(poLineData.getPlant().equals("1102")) {
////				    toEmailIds.add("vacct2@alkylamines.com");
////				}else {
////					toEmailIds.add(asnDetails.getCreatedBy().getEmail());
////				}
//				
//                List<String> ccEmailIds = new ArrayList<>();	
//                
////                if(poLineData.getPlant().equals("1102")) {
////                	ccEmailIds.add(asnDetails.getCreatedBy().getEmail());
////				}
//                
//                
////                for(String ccMailIdList:ccList) {
////                	ccEmailIds.add(ccMailIdList);
////                }
//			//	ccEmailIds.addAll(ccList);
//
////				List<String> ccEmailIds = new ArrayList<>();
////				
////				ccEmailIds.add(AppBaseConstant.PURCHASE_TEAM_1);
//
//				
//
//              mailService.sentMailByTemplateAsync(mailTemplate, map, toEmailIds, ccEmailIds, true);
//              resp=new CustomResponseDto(true,"Mail Sucessfully Sent");
//			}
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//			resp=new CustomResponseDto(false,"Mail Sending Failed");
//		}
//		//return null;
//		return resp;
//		
//	}
	
	
	@Transactional(propagation=Propagation.REQUIRED)
	public void sendMailOnServiceSheetApproval(Long asnId) {
		// TODO Auto-generated method stub
		try {
	
			AdvanceShipmentNoticeDto asnDetails = asnService.findDto("getASNDetailsByASNId",AbstractContextServiceImpl.getParamMap("asnId", asnId));
			
			PurchaseOrderLineDto poLineData = poLineService.findDto("getPOLineByPONumber",AbstractContextServiceImpl.getParamMap("poId", asnDetails.getPo().getPurchaseOrderId()));
		  
			MailDto mailDto = new MailDto();
				
			mailDto.setSubject("Service Sheet Number " + asnDetails.getServiceSheetNo() + " - Approved");

			// Compose the full mail content
			StringBuilder mailContent = new StringBuilder();
			mailContent.append("<p>Dear ").append(asnDetails.getCreatedBy().getName()).append("<br/>")
			    .append("<p>Greetings!<br/><br/>")
			    .append(" Service Note Number: ").append(asnDetails.getServiceSheetNo())
			    .append(" created against Service Order ") // Material details appended here
			    .append(asnDetails.getPo().getPurchaseOrderNumber())
			    .append(" is approved by ")
		//	    .append("Vinayak Pawar").append(".")
			    .append(asnDetails.getSsnApprovedBy().getName()).append(".")
			    .append("<br/><br/>Regards<br/>Team Alkyl<br/></body></html>");
			
			// Set mail content
			mailDto.setMailContent(mailContent.toString());
			
			if (asnDetails.getInvoice() != null) {
			    try {
			        String ssnNo = asnDetails.getServiceSheetNo(); 
			        String folderPath = "D:\\SSNInvoiceUpload\\" + ssnNo + "\\";

			        File folder = new File(folderPath);

			        if (folder.exists() && folder.isDirectory()) {
			            File[] files = folder.listFiles();

			            if (files != null && files.length > 0) {
			                File invoiceFile = files[0]; 
			                String fileName = invoiceFile.getName();
			                String filePath = folderPath;
		                
			                mailDto.setFileName(fileName);
			                mailDto.setFilePath(filePath);

			                System.out.println("Attachment set: " + filePath);
			            } else {
			                System.out.println("No files found in folder: " + folderPath);
			            }
			        } else {
			            System.out.println("Folder not found: " + folderPath);
			        }

			    } catch (Exception e) {
			        e.printStackTrace();
			        // log.error("Unable to attach invoice: " + e.getMessage(), e);
			    }
			}

			List<String> recipientList = new ArrayList<>();
		
			recipientList.add(asnDetails.getCreatedBy().getEmail());
//			if(poLineData.getPlant().equals("1102"))
//			{
//			    recipientList.add("vacct2@alkylamines.com");
//			}
//			else 
//			{
//			    recipientList.add(asnDetails.getCreatedBy().getEmail());
//			}
			
			mailDto.setRecipientList(recipientList);
			
			List<String> CcList = new ArrayList<>();
//			if(poLineData.getPlant().equals("1102"))
//			{
//				CcList.add(asnDetails.getCreatedBy().getEmail());
//			}
			
			mailDto.setCcList(CcList);
			mailService.sendEmail(mailDto,true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
			
	}
	
	
	@Transactional(propagation=Propagation.REQUIRED)
	public void sendMailOnSubmitServiceSheet(AdvanceShipmentNoticeDto asn) {
		// TODO Auto-generated method stub
		try {
			
			Map<String, Object> params= new HashMap<>();
			params.put("username",asn.getSsnApproverId());
			
			UserDto userList=userService.findDto("getUserDetailsbyUserName", params);
		
			MailDto mailDto = new MailDto();
						
			mailDto.setSubject("Approval Required for SSN"+"-"+asn.getServiceSheetNo());

			// Compose the full mail content
			StringBuilder mailContent = new StringBuilder();
			mailContent.append("<p>Hi Sir/Madam</p>")
			    .append("<p>Approval Required for Below SSN Created By ").append(asn.getCreatedBy().getName()).append("<br/>").append("<br/>")
			    .append("SSN No: ").append(asn.getServiceSheetNo()).append("<br/>").append("<br/>")
			    .append("Please Login on below link to Approve/Reject.<br/><br/>")
			    .append("<a href='https://portal.alkylamines.com/'>https://portal.alkylamines.com/</a>")
			    .append("<br/><br/>Regards<br/>Team Alkyl<br/></body></html>");
			
			// Set mail content
			mailDto.setMailContent(mailContent.toString());
		    List<String> recipientList = new ArrayList<>();
			recipientList.add(userList.getEmail());
			mailDto.setRecipientList(recipientList);
			List<String> CcList = new ArrayList<>();
			mailDto.setCcList(CcList);
			mailService.sendEmail(mailDto,true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
			
	}


	
}
