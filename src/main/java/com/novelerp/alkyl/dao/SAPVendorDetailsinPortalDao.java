package com.novelerp.alkyl.dao;

import java.util.List;

import com.novelerp.alkyl.dto.AdvancePaymentDto;
import com.novelerp.alkyl.dto.PurchaseOrderDto;
import com.novelerp.alkyl.dto.SAPVendorDetailsinPortalDto;
import com.novelerp.alkyl.entity.AdvancePayment;
import com.novelerp.alkyl.entity.SAPVendorDetailsinPortal;
import com.novelerp.core.dao.CommonDao;

public interface SAPVendorDetailsinPortalDao extends CommonDao<SAPVendorDetailsinPortal, SAPVendorDetailsinPortalDto>{

	List<SAPVendorDetailsinPortalDto> getvendorByName();

	

//	List<SAPVendorDetailsinPortalDto> getvendorAddressByName(String vendorName);

}
