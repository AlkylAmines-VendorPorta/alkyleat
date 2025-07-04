package com.novelerp.alkyl.dao.impl;

import javax.annotation.PostConstruct;

import org.springframework.stereotype.Repository;

import com.novelerp.alkyl.dao.BKPBidderDao;
import com.novelerp.alkyl.dto.BKPBidderDto;
import com.novelerp.alkyl.entity.BKPBidder;
import com.novelerp.core.dao.impl.AbstractJpaDAO;

@Repository
public class BKPBidderDaoImpl extends AbstractJpaDAO<BKPBidder, BKPBidderDto> implements BKPBidderDao{

	@PostConstruct
	public void postConstruct() {
		setClazz(BKPBidder.class, BKPBidderDto.class);
	}
	
	 public String getBKPBidderByBidderAndOffer(){
	       	StringBuilder jpql= new StringBuilder();
	       	jpql.append(" SELECT A FROM BKPBidder A");
	    	jpql.append(" WHERE A.bidderId=:bidderId and A.vendorOfferNo=:offerNo ");
	       	return jpql.toString();
	   	}
}
