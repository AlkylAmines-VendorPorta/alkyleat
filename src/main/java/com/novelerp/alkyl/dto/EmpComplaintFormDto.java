package com.novelerp.alkyl.dto;

import com.novelerp.appbase.master.dto.AttachmentDto;
import com.novelerp.appcontext.dto.CommonContextDto;

public class EmpComplaintFormDto extends CommonContextDto{
	private static final long serialVersionUID = 1L;
	private Long empComplaintFormId;
	private String empName;
	private String empId;
	private String empDepartment;
	private String empLocation;
	private String natureofComplaint;
	private String descriptionofComplaint;
	private AttachmentDto attachment;
	public Long getEmpComplaintFormId() {
		return empComplaintFormId;
	}
	public void setEmpComplaintFormId(Long empComplaintFormId) {
		this.empComplaintFormId = empComplaintFormId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public String getEmpDepartment() {
		return empDepartment;
	}
	public void setEmpDepartment(String empDepartment) {
		this.empDepartment = empDepartment;
	}
	public String getEmpLocation() {
		return empLocation;
	}
	public void setEmpLocation(String empLocation) {
		this.empLocation = empLocation;
	}
	public String getNatureofComplaint() {
		return natureofComplaint;
	}
	public void setNatureofComplaint(String natureofComplaint) {
		this.natureofComplaint = natureofComplaint;
	}
	public String getDescriptionofComplaint() {
		return descriptionofComplaint;
	}
	public void setDescriptionofComplaint(String descriptionofComplaint) {
		this.descriptionofComplaint = descriptionofComplaint;
	}

	public AttachmentDto getAttachment() {
		return attachment;
	}
	public void setAttachment(AttachmentDto attachment) {
		this.attachment = attachment;
	}
	@Override
	public String toString() {
		return "EmpComplaintFormDto [empComplaintFormId=" + empComplaintFormId + ", empName=" + empName + ", empId="
				+ empId + ", empDepartment=" + empDepartment + ", empLocation=" + empLocation + ", natureofComplaint="
				+ natureofComplaint + ", descriptionofComplaint=" + descriptionofComplaint + ", attachment="
				+ attachment + "]";
	}
	
	
	
}
