package com.novelerp.alkyl.validator;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.novelerp.alkyl.dto.AdvancePaymentDto;
import com.novelerp.alkyl.dto.GateEntryDto;
import com.novelerp.alkyl.dto.GateEntryLineDto;
import com.novelerp.core.dto.Errors;
import com.novelerp.core.util.ValidationUtil;
import com.novelerp.core.validator.Validator;


@Component
public class GateEntryValidator implements Validator {
	
	@Autowired
	private ValidationUtil validationUtil;
	
	@Override
	public void validate(Object object, Errors errors) {
		// TODO Auto-generated method stub
		
	}
	
	public void validateGateEntry(GateEntryDto gateentry, Errors errors){
		
		if(null==gateentry){
			
			validationUtil.reject(errors, "Empty Form ", "Please Fill Data");
		}
		
		if(gateentry.getPlant()==null || gateentry.getPlant().equals("")) {
			validationUtil.reject(errors, "Plant Error", "Please Select Plant");
		}
		
		
		if(gateentry.getDocType().equals("")) {
			validationUtil.reject(errors, "docType Error", "Please Select Doc Type");
		}
		
		if(gateentry.getDocType().equals("RGP") && gateentry.getReturnBy()==null) {
			validationUtil.reject(errors, "Return Date Error", "Please Select Expected Return Date");
		}
		
		
			for(GateEntryLineDto lineDto:gateentry.getGateEntryLineList()){
		
		                if((lineDto.getMaterialQty()==null) || (lineDto.getMaterialQty()==0.0)) {
			              validationUtil.reject(errors, "GateLine QTY Error", "QTY cannot be null");
		                    }
		                
		                if(lineDto.getPurpose()==null || lineDto.getPurpose().equals("")) {
		                	validationUtil.reject(errors, "Purpose Error", "Purpose cannot be null");
		                }
	    }
	}

}
