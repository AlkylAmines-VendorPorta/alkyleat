package com.novelerp.alkyl.dao;

import java.util.List;
import java.util.Map;

import com.novelerp.alkyl.dto.EnquiryDto;
import com.novelerp.alkyl.dto.QcfFilterDto;
import com.novelerp.alkyl.entity.Enquiry;
import com.novelerp.core.dao.CommonDao;
import com.novelerp.eat.dto.BidderDto;

public interface VendorEnquiryDao extends CommonDao<Enquiry, EnquiryDto>{
	public String getNewEnqNo();

	public List<EnquiryDto> getBidEnqDetails();

	List<EnquiryDto> getQCFFilterQuery(QcfFilterDto dto);

	public String getEnquiryForNegotiate();

	



	

	//public String getNewEnqNo(String Doctype);

	

//	public String getNewEnqNo(List<BidderDto> itemPRListDoctype);


}
