package com.novelerp.alkyl.service.impl;


import java.util.List;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.novelerp.alkyl.dao.SAPVendorDetailsinPortalDao;
import com.novelerp.alkyl.dto.PurchaseOrderDto;
import com.novelerp.alkyl.dto.SAPVendorDetailsinPortalDto;
import com.novelerp.alkyl.entity.SAPVendorDetailsinPortal;

import com.novelerp.alkyl.service.SAPVendorDetailsinPortalService;
import com.novelerp.appcontext.dto.ContextDto;
import com.novelerp.appcontext.dto.UserDto;
import com.novelerp.appcontext.service.ContextService;
import com.novelerp.appcontext.service.impl.AbstractContextServiceImpl;


@Service
public class SAPVendorDetailsinPortalServiceImpl extends AbstractContextServiceImpl<SAPVendorDetailsinPortal, SAPVendorDetailsinPortalDto> implements SAPVendorDetailsinPortalService{

	@Autowired
	private SAPVendorDetailsinPortalDao sapVendorDetailsinPortalDao;
	
	@Autowired
	@Qualifier("jwtUserContext")
	private ContextService contextService;
	
	@PostConstruct
	public void init(){
		super.init(SAPVendorDetailsinPortalServiceImpl.class, sapVendorDetailsinPortalDao, SAPVendorDetailsinPortal.class, SAPVendorDetailsinPortalDto.class);
		setByPassProxy(true);
	}
	
	
//	@Override
//	@Transactional(propagation=Propagation.REQUIRED)
//	public SAPVendorDetailsinPortalDto save(SAPVendorDetailsinPortalDto dto) {
//		
//		SAPVendorDetailsinPortalDto oldDto = findDto("getvendorByCode", AbstractContextServiceImpl.getParamMap("vendorCode", dto.getVendorCode()));
//		
//		if(oldDto!=null){
//			oldDto = getNewDtoFromOldDto(oldDto,dto);
//			oldDto = super.updateDto(oldDto);
//			
//		}else{
//			
//			oldDto = super.save(dto);
//		}
//		
//
//		return dto;
//	}
//	
//	
//	
//	private SAPVendorDetailsinPortalDto getNewDtoFromOldDto(SAPVendorDetailsinPortalDto oldDto,SAPVendorDetailsinPortalDto newDto){
//		oldDto.setVendorName(newDto.getVendorName());
//		oldDto.setVendorAddress(newDto.getVendorAddress());
//		return oldDto;
//	}
}
