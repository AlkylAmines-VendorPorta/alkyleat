package com.novelerp.alkyl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OCRSSNDto {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String vendor_code;
	private InvoiceData invoice_data;

	public String getVendor_code() {
		return vendor_code;
	}
	public void setVendor_code(String vendor_code) {
		this.vendor_code = vendor_code;
	}
	public InvoiceData getInvoice_data() {
		return invoice_data;
	}
	public void setInvoice_data(InvoiceData invoice_data) {
		this.invoice_data = invoice_data;
	}
	
	

}
