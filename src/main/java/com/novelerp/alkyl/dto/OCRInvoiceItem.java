package com.novelerp.alkyl.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OCRInvoiceItem {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private OCRInvoiceGSTDto cgst;
	private OCRInvoiceGSTDto igst;
	private OCRInvoiceGSTDto sgst;
	private String line_no;
	private String item_qty;
	private String material_code;
	private String grn_qty;
	private String cgst_percent;
	private String cgst_rate;
	private String igst_percent;
	private String igst_rate;
	private String sgst_percent;
	private String sgst_rate;
	private String amount;
	
	
	public String getLine_no() {
		return line_no;
	}
	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}
	public String getItem_qty() {
		return item_qty;
	}
	public void setItem_qty(String item_qty) {
		this.item_qty = item_qty;
	}
	public String getMaterial_code() {
		return material_code;
	}
	public void setMaterial_code(String material_code) {
		this.material_code = material_code;
	}
	public String getGrn_qty() {
		return grn_qty;
	}
	public void setGrn_qty(String grn_qty) {
		this.grn_qty = grn_qty;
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
	public String getCgst_percent() {
		return cgst_percent;
	}
	public void setCgst_percent(String cgst_percent) {
		this.cgst_percent = cgst_percent;
	}
	public String getCgst_rate() {
		return cgst_rate;
	}
	public void setCgst_rate(String cgst_rate) {
		this.cgst_rate = cgst_rate;
	}
	public String getIgst_percent() {
		return igst_percent;
	}
	public void setIgst_percent(String igst_percent) {
		this.igst_percent = igst_percent;
	}
	public String getIgst_rate() {
		return igst_rate;
	}
	public void setIgst_rate(String igst_rate) {
		this.igst_rate = igst_rate;
	}
	public String getSgst_percent() {
		return sgst_percent;
	}
	public void setSgst_percent(String sgst_percent) {
		this.sgst_percent = sgst_percent;
	}
	public String getSgst_rate() {
		return sgst_rate;
	}
	public void setSgst_rate(String sgst_rate) {
		this.sgst_rate = sgst_rate;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	
	

}
