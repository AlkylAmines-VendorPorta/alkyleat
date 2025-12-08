package com.novelerp.alkyl.dao.impl;

import java.util.List;

import javax.annotation.PostConstruct;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

import com.novelerp.alkyl.dao.SSNApproverDao;
import com.novelerp.alkyl.dto.SAPVendorDetailsinPortalDto;
import com.novelerp.alkyl.dto.SSNApproverDto;
import com.novelerp.alkyl.entity.SSNApprover;
import com.novelerp.core.dao.impl.AbstractJpaDAO;

@Repository
public class SSNApproverDaoImpl extends AbstractJpaDAO<SSNApprover, SSNApproverDto> implements SSNApproverDao {
	
	@PersistenceContext
	private EntityManager em;

	@PostConstruct
	public void postConstruct() {

		setClazz(SSNApprover.class, SSNApproverDto.class);
	}


	
	public List<SSNApproverDto> getssnApproverList() {
		StringBuilder jpql = new StringBuilder(" SELECT A.approver_emp_id as approverempid,A.approver_name as approvername FROM m_ssn_approver_list as A ");
		
		    Query query1 = getEntityManager().createNativeQuery(jpql.toString());
			@SuppressWarnings("unchecked")
			List<SSNApproverDto> resultSet = query1.getResultList();
            return resultSet;
		
		//return jpql.toString();
	}
	


}
