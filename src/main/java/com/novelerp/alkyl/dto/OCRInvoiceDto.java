package com.novelerp.alkyl.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OCRInvoiceDto {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String advanceShipmentNoticeNo;
	private String GRN_NO_103 ;
	private String GRN_NO_105;
	private String vendor_code;
	private InvoiceData invoice_data;
	
	

	public InvoiceData getInvoice_data() {
		return invoice_data;
	}

	public void setInvoice_data(InvoiceData invoice_data) {
		this.invoice_data = invoice_data;
	}

	public String getAdvanceShipmentNoticeNo() {
		return advanceShipmentNoticeNo;
	}

	public void setAdvanceShipmentNoticeNo(String advanceShipmentNoticeNo) {
		this.advanceShipmentNoticeNo = advanceShipmentNoticeNo;
	}

	public String getGRN_NO_103() {
		return GRN_NO_103;
	}

	public void setGRN_NO_103(String gRN_NO_103) {
		GRN_NO_103 = gRN_NO_103;
	}

	public String getGRN_NO_105() {
		return GRN_NO_105;
	}

	public void setGRN_NO_105(String gRN_NO_105) {
		GRN_NO_105 = gRN_NO_105;
	}

	public String getVendor_code() {
		return vendor_code;
	}

	public void setVendor_code(String vendor_code) {
		this.vendor_code = vendor_code;
	}
	
	
}
