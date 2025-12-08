package com.novelerp.alkyl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OCRSSNItem {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String line_no;
	private String service_qty;
	private String serviceSheetNo;
	private OCRInvoiceGSTDto cgst;
	private OCRInvoiceGSTDto igst;
	private OCRInvoiceGSTDto sgst;
	public String getLine_no() {
		return line_no;
	}
	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}
	public String getService_qty() {
		return service_qty;
	}
	public void setService_qty(String service_qty) {
		this.service_qty = service_qty;
	}
	
	public String getServiceSheetNo() {
		return serviceSheetNo;
	}
	public void setServiceSheetNo(String serviceSheetNo) {
		this.serviceSheetNo = serviceSheetNo;
	}
	public OCRInvoiceGSTDto getCgst() {
		return cgst;
	}
	public void setCgst(OCRInvoiceGSTDto cgst) {
		this.cgst = cgst;
	}
	public OCRInvoiceGSTDto getIgst() {
		return igst;
	}
	public void setIgst(OCRInvoiceGSTDto igst) {
		this.igst = igst;
	}
	public OCRInvoiceGSTDto getSgst() {
		return sgst;
	}
	public void setSgst(OCRInvoiceGSTDto sgst) {
		this.sgst = sgst;
	}
	
	

}
