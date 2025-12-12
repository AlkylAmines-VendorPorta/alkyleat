package com.novelerp.alkyl.dao.impl;

import javax.annotation.PostConstruct;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.novelerp.alkyl.dao.EmpComplaintFormDao;
import com.novelerp.alkyl.dto.EmpComplaintFormDto;
import com.novelerp.alkyl.entity.EmpComplaintForm;
import com.novelerp.core.dao.impl.AbstractJpaDAO;

@Repository
public class EmpComplaintFormDaoImpl extends AbstractJpaDAO<EmpComplaintForm,EmpComplaintFormDto> implements EmpComplaintFormDao{
	
	@PersistenceContext
	private EntityManager em;

	@PostConstruct
	public void postConstruct() {

		setClazz(EmpComplaintForm.class, EmpComplaintFormDto.class);
	}

}
