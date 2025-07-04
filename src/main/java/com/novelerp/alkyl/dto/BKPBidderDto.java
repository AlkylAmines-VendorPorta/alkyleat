package com.novelerp.alkyl.dto;

import java.util.Date;

import com.novelerp.appcontext.dto.CommonContextDto;

public class BKPBidderDto extends CommonContextDto{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Long bidderBkpId;
	private Long bidderId;
	private String bidderStatusCode;
	
	private String status;
	/*private CommercialBid commercialBid;*/
	private double rating;
	private long rateCount;
	/*private PR pr;*/
	private String basicAmt;
	private String otherChargeType;
	private String otherCharge; 
	private String taxAmt;
	private String grossAmt;
	private String remark;
	private String totalFreight;
	private String totalPKFWD;
	private String otherRates;
	private String splitBasicValue;
	private String splitGrossValue;
	private String splitLandedCost;
	private Long enquiry;
	private String isMailSent;
	private String otherTaxAmt;
	private String paymentTerms;
	private String negotiatorPaymentTerms;
	private String uploadExcelFile;
	private Date validityDateFrom;
	private Date validityDateTo;
	private String vendorOfferNo;
	private Date vendorOfferDate;
	private String headerFreightType;
	private String headerPKFWDType;
	private String headerOtherType;
	private String incoTerms;
	private String totalFreightChargeAmt;
	private String totalPackingChargeAmt;
	private String totalOtherChargeAmt;
	private String vendorIncoDescription;
	public Long getBidderBkpId() {
		return bidderBkpId;
	}
	public void setBidderBkpId(Long bidderBkpId) {
		this.bidderBkpId = bidderBkpId;
	}
	public Long getBidderId() {
		return bidderId;
	}
	public void setBidderId(Long bidderId) {
		this.bidderId = bidderId;
	}
	public String getBidderStatusCode() {
		return bidderStatusCode;
	}
	public void setBidderStatusCode(String bidderStatusCode) {
		this.bidderStatusCode = bidderStatusCode;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	public long getRateCount() {
		return rateCount;
	}
	public void setRateCount(long rateCount) {
		this.rateCount = rateCount;
	}
	public String getBasicAmt() {
		return basicAmt;
	}
	public void setBasicAmt(String basicAmt) {
		this.basicAmt = basicAmt;
	}
	public String getOtherChargeType() {
		return otherChargeType;
	}
	public void setOtherChargeType(String otherChargeType) {
		this.otherChargeType = otherChargeType;
	}
	public String getOtherCharge() {
		return otherCharge;
	}
	public void setOtherCharge(String otherCharge) {
		this.otherCharge = otherCharge;
	}
	public String getTaxAmt() {
		return taxAmt;
	}
	public void setTaxAmt(String taxAmt) {
		this.taxAmt = taxAmt;
	}
	public String getGrossAmt() {
		return grossAmt;
	}
	public void setGrossAmt(String grossAmt) {
		this.grossAmt = grossAmt;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getTotalFreight() {
		return totalFreight;
	}
	public void setTotalFreight(String totalFreight) {
		this.totalFreight = totalFreight;
	}
	public String getTotalPKFWD() {
		return totalPKFWD;
	}
	public void setTotalPKFWD(String totalPKFWD) {
		this.totalPKFWD = totalPKFWD;
	}
	public String getOtherRates() {
		return otherRates;
	}
	public void setOtherRates(String otherRates) {
		this.otherRates = otherRates;
	}
	public String getSplitBasicValue() {
		return splitBasicValue;
	}
	public void setSplitBasicValue(String splitBasicValue) {
		this.splitBasicValue = splitBasicValue;
	}
	public String getSplitGrossValue() {
		return splitGrossValue;
	}
	public void setSplitGrossValue(String splitGrossValue) {
		this.splitGrossValue = splitGrossValue;
	}
	public String getSplitLandedCost() {
		return splitLandedCost;
	}
	public void setSplitLandedCost(String splitLandedCost) {
		this.splitLandedCost = splitLandedCost;
	}
	public Long getEnquiry() {
		return enquiry;
	}
	public void setEnquiry(Long enquiry) {
		this.enquiry = enquiry;
	}
	public String getIsMailSent() {
		return isMailSent;
	}
	public void setIsMailSent(String isMailSent) {
		this.isMailSent = isMailSent;
	}
	public String getOtherTaxAmt() {
		return otherTaxAmt;
	}
	public void setOtherTaxAmt(String otherTaxAmt) {
		this.otherTaxAmt = otherTaxAmt;
	}
	public String getPaymentTerms() {
		return paymentTerms;
	}
	public void setPaymentTerms(String paymentTerms) {
		this.paymentTerms = paymentTerms;
	}
	public String getNegotiatorPaymentTerms() {
		return negotiatorPaymentTerms;
	}
	public void setNegotiatorPaymentTerms(String negotiatorPaymentTerms) {
		this.negotiatorPaymentTerms = negotiatorPaymentTerms;
	}
	public String getUploadExcelFile() {
		return uploadExcelFile;
	}
	public void setUploadExcelFile(String uploadExcelFile) {
		this.uploadExcelFile = uploadExcelFile;
	}
	public Date getValidityDateFrom() {
		return validityDateFrom;
	}
	public void setValidityDateFrom(Date validityDateFrom) {
		this.validityDateFrom = validityDateFrom;
	}
	public Date getValidityDateTo() {
		return validityDateTo;
	}
	public void setValidityDateTo(Date validityDateTo) {
		this.validityDateTo = validityDateTo;
	}
	public String getVendorOfferNo() {
		return vendorOfferNo;
	}
	public void setVendorOfferNo(String vendorOfferNo) {
		this.vendorOfferNo = vendorOfferNo;
	}
	public Date getVendorOfferDate() {
		return vendorOfferDate;
	}
	public void setVendorOfferDate(Date vendorOfferDate) {
		this.vendorOfferDate = vendorOfferDate;
	}
	public String getHeaderFreightType() {
		return headerFreightType;
	}
	public void setHeaderFreightType(String headerFreightType) {
		this.headerFreightType = headerFreightType;
	}
	public String getHeaderPKFWDType() {
		return headerPKFWDType;
	}
	public void setHeaderPKFWDType(String headerPKFWDType) {
		this.headerPKFWDType = headerPKFWDType;
	}
	public String getHeaderOtherType() {
		return headerOtherType;
	}
	public void setHeaderOtherType(String headerOtherType) {
		this.headerOtherType = headerOtherType;
	}
	public String getIncoTerms() {
		return incoTerms;
	}
	public void setIncoTerms(String incoTerms) {
		this.incoTerms = incoTerms;
	}
	public String getTotalFreightChargeAmt() {
		return totalFreightChargeAmt;
	}
	public void setTotalFreightChargeAmt(String totalFreightChargeAmt) {
		this.totalFreightChargeAmt = totalFreightChargeAmt;
	}
	public String getTotalPackingChargeAmt() {
		return totalPackingChargeAmt;
	}
	public void setTotalPackingChargeAmt(String totalPackingChargeAmt) {
		this.totalPackingChargeAmt = totalPackingChargeAmt;
	}
	public String getTotalOtherChargeAmt() {
		return totalOtherChargeAmt;
	}
	public void setTotalOtherChargeAmt(String totalOtherChargeAmt) {
		this.totalOtherChargeAmt = totalOtherChargeAmt;
	}
	public String getVendorIncoDescription() {
		return vendorIncoDescription;
	}
	public void setVendorIncoDescription(String vendorIncoDescription) {
		this.vendorIncoDescription = vendorIncoDescription;
	}
	
	

}
