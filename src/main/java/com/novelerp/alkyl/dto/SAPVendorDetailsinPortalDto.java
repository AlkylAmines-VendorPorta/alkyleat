package com.novelerp.alkyl.dto;

import com.novelerp.appcontext.dto.CommonContextDto;

public class SAPVendorDetailsinPortalDto extends CommonContextDto{

	private static final long serialVersionUID = 1L;
	private Long sapVendorDetailsinPortalId;
	private String vendorName;
	private String vendorCode;
	private String vendorAddress;
	public Long getSapVendorDetailsinPortalId() {
		return sapVendorDetailsinPortalId;
	}
	public void setSapVendorDetailsinPortalId(Long sapVendorDetailsinPortalId) {
		this.sapVendorDetailsinPortalId = sapVendorDetailsinPortalId;
	}
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getVendorAddress() {
		return vendorAddress;
	}
	public void setVendorAddress(String vendorAddress) {
		this.vendorAddress = vendorAddress;
	}
	@Override
	public String toString() {
		return "SAPVendorDetailsinPortalDto [sapVendorDetailsinPortalId=" + sapVendorDetailsinPortalId + ", vendorName="
				+ vendorName + ", vendorCode=" + vendorCode + ", vendorAddress=" + vendorAddress + "]";
	}
	
	
	
	
}
