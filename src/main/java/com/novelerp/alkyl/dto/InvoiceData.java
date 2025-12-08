package com.novelerp.alkyl.dto;

import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.novelerp.core.util.DateUtil;

@JsonIgnoreProperties(ignoreUnknown = true)

public class InvoiceData {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private String final_amount;
	private String invoice_amount_with_gst;
	@DateTimeFormat(pattern=DateUtil.DEFAULT_DATE_FORMAT)
	private String invoice_date;
	private String invoice_no;
	private String po_date;
	private String po_no;
	private List<OCRInvoiceItem> item;
	
	
	
	
	
	public String getFinal_amount() {
		return final_amount;
	}
	public void setFinal_amount(String final_amount) {
		this.final_amount = final_amount;
	}
	public String getInvoice_amount_with_gst() {
		return invoice_amount_with_gst;
	}
	public void setInvoice_amount_with_gst(String invoice_amount_with_gst) {
		this.invoice_amount_with_gst = invoice_amount_with_gst;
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
	public List<OCRInvoiceItem> getItem() {
		return item;
	}
	public void setItem(List<OCRInvoiceItem> item) {
		this.item = item;
	}
	
	
	
	
	
	
	

}
