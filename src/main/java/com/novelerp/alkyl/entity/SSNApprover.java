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
@Table(name="m_ssn_approver_list")
public class SSNApprover extends ContextPO{
	private static final long serialVersionUID = 1L;
	private Long ssnApproverListId;
	private String approverEmpId;
	private String approverName;
	
	@Id
	@SequenceGenerator(name = "m_ssn_approver_list_seq", sequenceName = "m_ssn_approver_list_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "m_ssn_approver_list_seq")
	@Column(name="m_ssn_approver_id",updatable = false)
	
	public Long getSsnApproverListId() {
		return ssnApproverListId;
	}
	public void setSsnApproverListId(Long ssnApproverListId) {
		this.ssnApproverListId = ssnApproverListId;
	}
	@Column(name="approver_emp_id")
	public String getApproverEmpId() {
		return approverEmpId;
	}
	public void setApproverEmpId(String approverEmpId) {
		this.approverEmpId = approverEmpId;
	}
	
	@Column(name="approver_name")
	public String getApproverName() {
		return approverName;
	}
	public void setApproverName(String approverName) {
		this.approverName = approverName;
	}
	
	

}
