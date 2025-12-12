package com.novelerp.alkyl.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import com.novelerp.appbase.master.entity.Attachment;
import com.novelerp.appcontext.entity.ContextPO;

@Entity
@Table(name="t_employee_complaint_form")
public class EmpComplaintForm extends ContextPO{
	
	private static final long serialVersionUID = 1L;
	private Long empComplaintFormId;
	private String empName;
	private String empId;
	private String empDepartment;
	private String empLocation;
	private String natureofComplaint;
	private String descriptionofComplaint;
	private Attachment attachment;
	
	@Id
	@SequenceGenerator(name = "t_employee_complaint_form_seq", sequenceName = "t_employee_complaint_form_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "t_employee_complaint_form_seq")
	@Column(name="t_emp_complaint_id",updatable = false)
	public Long getEmpComplaintFormId() {
		return empComplaintFormId;
	}
	public void setEmpComplaintFormId(Long empComplaintFormId) {
		this.empComplaintFormId = empComplaintFormId;
	}
	
	@Column(name="employee_Name")
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	
	@Column(name="employee_id")
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	
	@Column(name="employee_department")
	public String getEmpDepartment() {
		return empDepartment;
	}
	public void setEmpDepartment(String empDepartment) {
		this.empDepartment = empDepartment;
	}
	
	@Column(name="employee_location")
	public String getEmpLocation() {
		return empLocation;
	}
	public void setEmpLocation(String empLocation) {
		this.empLocation = empLocation;
	}
	
	@Column(name="nature_of_complaint")
	public String getNatureofComplaint() {
		return natureofComplaint;
	}
	public void setNatureofComplaint(String natureofComplaint) {
		this.natureofComplaint = natureofComplaint;
	}
	
	@Column(name="description_of_complaint")
	public String getDescriptionofComplaint() {
		return descriptionofComplaint;
	}
	public void setDescriptionofComplaint(String descriptionofComplaint) {
		this.descriptionofComplaint = descriptionofComplaint;
	}
	
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="attachment_doc", referencedColumnName="m_attachment_id")
	public Attachment getAttachment() {
		return attachment;
	}
	public void setAttachment(Attachment attachment) {
		this.attachment = attachment;
	}
	
	

	
	

}
