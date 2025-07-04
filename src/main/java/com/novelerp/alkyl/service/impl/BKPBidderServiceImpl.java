package com.novelerp.alkyl.service.impl;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.novelerp.alkyl.dao.BKPBidderDao;
import com.novelerp.alkyl.dto.BKPBidderDto;
import com.novelerp.alkyl.entity.BKPBidder;
import com.novelerp.alkyl.service.BKPBidderService;
import com.novelerp.appcontext.service.impl.AbstractContextServiceImpl;
import com.novelerp.eat.dto.BidderDto;
import com.novelerp.eat.service.impl.BidderServiceImpl;

@Service
public class BKPBidderServiceImpl extends AbstractContextServiceImpl<BKPBidder, BKPBidderDto> implements BKPBidderService{
	private Logger log = LoggerFactory.getLogger(BKPBidderServiceImpl.class);
	
	@Autowired
	private BKPBidderDao bkpBidderDao;
	
	@PostConstruct
	private void init(){
		super.init(BidderServiceImpl.class, bkpBidderDao, BKPBidder.class, BKPBidderDto.class);
		/*setObjectConverter(bidderConverter);*/
		setByPassProxy(true);
	}

	@Override
	public void saveBidderValue(BidderDto bidderDto) {
		BKPBidderDto dto = new BKPBidderDto();
		dto.setBidderId(bidderDto.getBidderId());
		if(null!=bidderDto.getBasicAmt()) {
		dto.setBasicAmt(bidderDto.getBasicAmt());
		}
		if(null!=bidderDto.getBidderStatusCode()) {
			dto.setBidderStatusCode(bidderDto.getBidderStatusCode());
		}
		if(null!=bidderDto.getEnquiry()) {
			dto.setEnquiry(bidderDto.getEnquiry().getEnquiryId());
		}
		if(null!=bidderDto.getGrossAmt()) {
			dto.setGrossAmt(bidderDto.getGrossAmt());
		}
		if(null!=bidderDto.getHeaderFreightType()) {
			dto.setHeaderFreightType(bidderDto.getHeaderFreightType());
		}
		if(null!=bidderDto.getHeaderOtherType()) {
			dto.setHeaderOtherType(bidderDto.getHeaderOtherType());
		}
		if(null!=bidderDto.getHeaderPKFWDType()) {
			dto.setHeaderPKFWDType(bidderDto.getHeaderPKFWDType());
		}
		if(null!=bidderDto.getIncoTerms()) {
			dto.setIncoTerms(bidderDto.getIncoTerms());
		}
		if(null!=bidderDto.getIsMailSent()) {
			dto.setIsMailSent(bidderDto.getIsMailSent());
		}
		if(null!=bidderDto.getNegotiatorPaymentTerms()) {
			dto.setNegotiatorPaymentTerms(bidderDto.getNegotiatorPaymentTerms());
		}
		if(null!=bidderDto.getOtherCharge()) {
			dto.setOtherCharge(bidderDto.getOtherCharge());
		}
		if(null!=bidderDto.getOtherChargeType()) {
			dto.setOtherChargeType(bidderDto.getOtherChargeType());
		}
		if(null!=bidderDto.getOtherRates()) {
			dto.setOtherRates(bidderDto.getOtherRates());
		}
		if(null!=bidderDto.getOtherTaxAmt()) {
			dto.setOtherTaxAmt(bidderDto.getOtherTaxAmt());
		}
		if(null!=bidderDto.getPaymentTerms()) {
			dto.setPaymentTerms(bidderDto.getPaymentTerms());
		}
		dto.setRateCount(bidderDto.getRateCount());
		dto.setRating(bidderDto.getRating());
		if(null!=bidderDto.getRemark()) {
			dto.setRemark(bidderDto.getRemark());
		}
		if(null!=bidderDto.getSplitBasicValue()) {
			dto.setSplitBasicValue(bidderDto.getSplitBasicValue());
		}
		if(null!=bidderDto.getSplitGrossValue()) {
			dto.setSplitGrossValue(bidderDto.getSplitGrossValue());
		}
		if(null!=bidderDto.getSplitLandedCost()) {
			dto.setSplitLandedCost(bidderDto.getSplitLandedCost());
		}
		if(null!=bidderDto.getStatus()) {
			dto.setStatus(bidderDto.getStatus());
		}
		if(null!=bidderDto.getTaxAmt()) {
			dto.setTaxAmt(bidderDto.getTaxAmt());
		}
		if(null!=bidderDto.getTotalFreight()) {
			dto.setTotalFreight(bidderDto.getTotalFreight());
		}
		if(null!=bidderDto.getTotalFreightChargeAmt()) {
			dto.setTotalFreightChargeAmt(bidderDto.getTotalFreightChargeAmt());
		}
		if(null!=bidderDto.getTotalOtherChargeAmt()) {
			dto.setTotalOtherChargeAmt(bidderDto.getTotalOtherChargeAmt());
		}
		if(null!=bidderDto.getTotalPackingChargeAmt()) {
			dto.setTotalPackingChargeAmt(bidderDto.getTotalPackingChargeAmt());
		}
		if(null!=bidderDto.getTotalPKFWD()) {
			dto.setTotalPKFWD(bidderDto.getTotalPKFWD());
		}
		if(null!=bidderDto.getValidityDateFrom()) {
			dto.setValidityDateFrom(bidderDto.getValidityDateFrom());
		}
		if(null!=bidderDto.getValidityDateTo()) {
			dto.setValidityDateTo(bidderDto.getValidityDateTo());
		}
		if(null!=bidderDto.getVendorIncoDescription()) {
			dto.setVendorIncoDescription(bidderDto.getVendorIncoDescription());
		}
		if(null!=bidderDto.getVendorOfferDate()) {
			dto.setVendorOfferDate(bidderDto.getVendorOfferDate());
		}
		if(null!=bidderDto.getVendorOfferNo()) {
			dto.setVendorOfferNo(bidderDto.getVendorOfferNo());
		}
		dto.setIsActive("Y");
		super.save(dto);
	}
}
