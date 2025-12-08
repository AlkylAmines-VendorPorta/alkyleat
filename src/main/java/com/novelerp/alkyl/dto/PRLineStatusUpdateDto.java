package com.novelerp.alkyl.dto;

import com.novelerp.appcontext.dto.CommonContextDto;

public class PRLineStatusUpdateDto extends CommonContextDto {
	
	private String prNumber;
	private String prLineNumber;
	private String sapStatus;
	
	public String getPrNumber() {
		return prNumber;
	}
	public void setPrNumber(String prNumber) {
		this.prNumber = prNumber;
	}
	public String getPrLineNumber() {
		return prLineNumber;
	}
	public void setPrLineNumber(String prLineNumber) {
		this.prLineNumber = prLineNumber;
	}
	public String getSapStatus() {
		return sapStatus;
	}
	public void setSapStatus(String sapStatus) {
		this.sapStatus = sapStatus;
	}
	@Override
	public String toString() {
		return "PRLineStatusUpdateDto [prNumber=" + prNumber + ", prLineNumber=" + prLineNumber + ", sapStatus="
				+ sapStatus + "]";
	}
	
	

}
