package com.novelerp.alkyl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SAPSSNNODto {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String ServiceSheetNo;
	private String CreatedBy;
	private String SSNNO;
	private String CreatedNo;
	private String shorttext;
	private String PONO;
	private String lineitem;
	private String Postingdate;
	private String Refrence;
	private String Amount;
	private String Msg;
	public String getServiceSheetNo() {
		return ServiceSheetNo;
	}
	public void setServiceSheetNo(String serviceSheetNo) {
		ServiceSheetNo = serviceSheetNo;
	}
	public String getCreatedBy() {
		return CreatedBy;
	}
	public void setCreatedBy(String createdBy) {
		CreatedBy = createdBy;
	}
	public String getSSNNO() {
		return SSNNO;
	}
	public void setSSNNO(String sSNNO) {
		SSNNO = sSNNO;
	}
	public String getCreatedNo() {
		return CreatedNo;
	}
	public void setCreatedNo(String createdNo) {
		CreatedNo = createdNo;
	}
	public String getShorttext() {
		return shorttext;
	}
	public void setShorttext(String shorttext) {
		this.shorttext = shorttext;
	}
	public String getPONO() {
		return PONO;
	}
	public void setPONO(String pONO) {
		PONO = pONO;
	}
	public String getLineitem() {
		return lineitem;
	}
	public void setLineitem(String lineitem) {
		this.lineitem = lineitem;
	}
	public String getPostingdate() {
		return Postingdate;
	}
	public void setPostingdate(String postingdate) {
		Postingdate = postingdate;
	}
	public String getRefrence() {
		return Refrence;
	}
	public void setRefrence(String refrence) {
		Refrence = refrence;
	}
	public String getAmount() {
		return Amount;
	}
	public void setAmount(String amount) {
		Amount = amount;
	}
	public String getMsg() {
		return Msg;
	}
	public void setMsg(String msg) {
		Msg = msg;
	}
	
	
}
