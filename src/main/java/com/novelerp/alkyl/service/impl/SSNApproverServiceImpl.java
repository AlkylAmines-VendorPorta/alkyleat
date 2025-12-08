package com.novelerp.alkyl.service.impl;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.novelerp.alkyl.dao.SAPVendorDetailsinPortalDao;
import com.novelerp.alkyl.dao.SSNApproverDao;
import com.novelerp.alkyl.dto.SAPVendorDetailsinPortalDto;
import com.novelerp.alkyl.dto.SSNApproverDto;
import com.novelerp.alkyl.entity.SAPVendorDetailsinPortal;
import com.novelerp.alkyl.entity.SSNApprover;
import com.novelerp.alkyl.service.SSNApproverService;
import com.novelerp.appcontext.service.impl.AbstractContextServiceImpl;

@Service
public class SSNApproverServiceImpl extends AbstractContextServiceImpl<SSNApprover, SSNApproverDto> implements SSNApproverService{
	
	@Autowired
	private SSNApproverDao ssnApproverDao;
	@PostConstruct
	public void init(){
		super.init(SSNApproverServiceImpl.class, ssnApproverDao, SSNApprover.class, SSNApproverDto.class);
		setByPassProxy(true);
	}

}
