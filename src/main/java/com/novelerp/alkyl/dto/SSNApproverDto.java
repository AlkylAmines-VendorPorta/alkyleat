package com.novelerp.alkyl.dto;

import com.novelerp.appcontext.dto.CommonContextDto;

public class SSNApproverDto extends CommonContextDto{
	private static final long serialVersionUID = 1L;
	private Long ssnApproverListId;
	private String approverEmpId;
	private String approverName;
	public Long getSsnApproverListId() {
		return ssnApproverListId;
	}
	public void setSsnApproverListId(Long ssnApproverListId) {
		this.ssnApproverListId = ssnApproverListId;
	}
	public String getApproverEmpId() {
		return approverEmpId;
	}
	public void setApproverEmpId(String approverEmpId) {
		this.approverEmpId = approverEmpId;
	}
	public String getApproverName() {
		return approverName;
	}
	public void setApproverName(String approverName) {
		this.approverName = approverName;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
