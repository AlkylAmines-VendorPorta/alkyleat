package com.novelerp.alkyl.service;

import com.novelerp.alkyl.dto.BKPBidderDto;
import com.novelerp.alkyl.entity.BKPBidder;
import com.novelerp.core.service.CommonService;
import com.novelerp.eat.dto.BidderDto;

public interface BKPBidderService extends CommonService<BKPBidder, BKPBidderDto>{

	void saveBidderValue(BidderDto bidderDto);
}
