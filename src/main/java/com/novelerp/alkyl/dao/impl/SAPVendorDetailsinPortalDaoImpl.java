package com.novelerp.alkyl.dao.impl;

import java.util.List;

import javax.annotation.PostConstruct;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

import com.novelerp.alkyl.dao.PurchaseOrderDao;
import com.novelerp.alkyl.dao.SAPVendorDetailsinPortalDao;
import com.novelerp.alkyl.dto.SAPVendorDetailsinPortalDto;
import com.novelerp.alkyl.entity.SAPVendorDetailsinPortal;
import com.novelerp.core.dao.impl.AbstractJpaDAO;

@Repository
public class SAPVendorDetailsinPortalDaoImpl extends AbstractJpaDAO<SAPVendorDetailsinPortal, SAPVendorDetailsinPortalDto> implements SAPVendorDetailsinPortalDao{
	
	@PersistenceContext
	private EntityManager em;

	@PostConstruct
	public void postConstruct() {

		setClazz(SAPVendorDetailsinPortal.class, SAPVendorDetailsinPortalDto.class);
	}
	
	
	public List<SAPVendorDetailsinPortalDto> getvendorByName() {
		StringBuilder jpql = new StringBuilder(" SELECT A.vendorName as vendorName,A.vendorCode as vendorCode FROM t_sapvendor_details_in_portal as A ");
		
		 Query query1 = getEntityManager().createNativeQuery(jpql.toString());
			@SuppressWarnings("unchecked")
			List<SAPVendorDetailsinPortalDto> resultSet = query1.getResultList();
            return resultSet;
		
		//return jpql.toString();
	}
	
//	public List<SAPVendorDetailsinPortalDto> getvendorAddressByName(String vendorName) {
//		StringBuilder jpql = new StringBuilder(" SELECT A.vendorAddress as vendorAddress FROM t_sapvendor_details_in_portal as A ")
//		.append("Where A.vendorName:="+vendorName);
//		 Query query1 = getEntityManager().createNativeQuery(jpql.toString());
//			@SuppressWarnings("unchecked")
//			List<SAPVendorDetailsinPortalDto> resultSet = query1.getResultList();
//            return resultSet;
//		
//		//return jpql.toString();
//	}

	
	
	public String getvendorAddressByName(){
		StringBuilder jpql = new StringBuilder()
				.append(" Select A from SAPVendorDetailsinPortal A ")
				.append(" WHERE A.vendorName=:vendorName and A.vendorCode=:vendorCode");
			return jpql.toString();
	}
	
	public String getvendorByCode(){
		StringBuilder jpql = new StringBuilder()
				.append(" Select A from SAPVendorDetailsinPortal A ")
				.append(" WHERE A.vendorCode=:vendorCode");
			return jpql.toString();
	}
	
}
