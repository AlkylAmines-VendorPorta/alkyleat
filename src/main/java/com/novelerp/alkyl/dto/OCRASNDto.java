package com.novelerp.alkyl.dto;

import java.util.List;

public class OCRASNDto {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String advanceShipmentNoticeNo;
	private String vendor_code;
	private String final_amount;
	private String invoice_date;
	private String invoice_no;
	private String po_date;
	private String po_no;
	private String grn_NO_105;
	private String grn_NO_103;
	private String posting_date;
	private List<OCRASNItemDto> item;
	public String getAdvanceShipmentNoticeNo() {
		return advanceShipmentNoticeNo;
	}
	public void setAdvanceShipmentNoticeNo(String advanceShipmentNoticeNo) {
		this.advanceShipmentNoticeNo = advanceShipmentNoticeNo;
	}
	public String getVendor_code() {
		return vendor_code;
	}
	public void setVendor_code(String vendor_code) {
		this.vendor_code = vendor_code;
	}
	public String getFinal_amount() {
		return final_amount;
	}
	public void setFinal_amount(String final_amount) {
		this.final_amount = final_amount;
	}
	public String getInvoice_date() {
		return invoice_date;
	}
	public void setInvoice_date(String invoice_date) {
		this.invoice_date = invoice_date;
	}
	public String getInvoice_no() {
		return invoice_no;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}
	public String getPo_date() {
		return po_date;
	}
	public void setPo_date(String po_date) {
		this.po_date = po_date;
	}
	public String getPo_no() {
		return po_no;
	}
	public void setPo_no(String po_no) {
		this.po_no = po_no;
	}
	public String getGrn_NO_105() {
		return grn_NO_105;
	}
	public void setGrn_NO_105(String grn_NO_105) {
		this.grn_NO_105 = grn_NO_105;
	}
	public String getGrn_NO_103() {
		return grn_NO_103;
	}
	public void setGrn_NO_103(String grn_NO_103) {
		this.grn_NO_103 = grn_NO_103;
	}
	public List<OCRASNItemDto> getItem() {
		return item;
	}
	public void setItem(List<OCRASNItemDto> item) {
		this.item = item;
	}
	public String getPosting_date() {
		return posting_date;
	}
	public void setPosting_date(String posting_date) {
		this.posting_date = posting_date;
	}
	
	
	
}
