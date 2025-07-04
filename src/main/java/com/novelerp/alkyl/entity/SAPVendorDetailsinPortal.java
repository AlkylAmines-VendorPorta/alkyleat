package com.novelerp.alkyl.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.novelerp.appcontext.entity.ContextPO;

@Entity
@Table(name="t_sapvendor_details_in_portal")
public class SAPVendorDetailsinPortal extends ContextPO{
	private static final long serialVersionUID = 1L;
	private Long sapVendorDetailsinPortalId;
	private String vendorName;
	private String vendorCode;
	private String vendorAddress;
	
	@Id
	@SequenceGenerator(name = "t_sapvendor_details_in_portal_seq", sequenceName = "t_sapvendor_details_in_portal_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "t_sapvendor_details_in_portal_seq")
	@Column(name="t_sapvendor_details_in_portal_id",updatable = false)
	
	public Long getSapVendorDetailsinPortalId() {
		return sapVendorDetailsinPortalId;
	}
	public void setSapVendorDetailsinPortalId(Long sapVendorDetailsinPortalId) {
		this.sapVendorDetailsinPortalId = sapVendorDetailsinPortalId;
	}
	
	@Column(name="vendorname")
	public String getVendorName() {
		return vendorName;
	}
	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}
	
	@Column(name="vendorcode")
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	
	
	@Column(name="vendoraddress")
	public String getVendorAddress() {
		return vendorAddress;
	}
	public void setVendorAddress(String vendorAddress) {
		this.vendorAddress = vendorAddress;
	}
	
	


}
