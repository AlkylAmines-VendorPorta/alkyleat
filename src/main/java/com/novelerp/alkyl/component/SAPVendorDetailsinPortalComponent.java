package com.novelerp.alkyl.component;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.novelerp.alkyl.dto.SAPVendorDetailsinPortalDto;
import com.novelerp.alkyl.service.PurchaseOrderService;
import com.novelerp.alkyl.service.SAPVendorDetailsinPortalService;
import com.novelerp.alkyl.service.SAPVendorInventoryService;
import com.novelerp.appcontext.dto.BPartnerDto;
import com.novelerp.appcontext.dto.UserDetailsDto;
import com.novelerp.appcontext.dto.UserDto;
import com.novelerp.appcontext.service.impl.AbstractContextServiceImpl;
import com.novelerp.commons.util.CommonUtil;

@Component
public class SAPVendorDetailsinPortalComponent {
	
	@Autowired
	private SAPVendorDetailsinPortalService vendorService;

public Boolean saveVendorFromSAP(SAPVendorDetailsinPortalDto vendorDto) {
		
		if(vendorDto == null){
			return false;
		}
		if(CommonUtil.isStringEmpty(vendorDto.getVendorCode())){
			return false;
		}
		try {

			vendorDto = vendorService.save(vendorDto);

		}catch (Exception e) {
		return false;
		}
		return true;
		
	}



	
}

	

