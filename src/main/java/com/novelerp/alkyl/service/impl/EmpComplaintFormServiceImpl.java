package com.novelerp.alkyl.service.impl;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.novelerp.alkyl.dao.EmpComplaintFormDao;
import com.novelerp.alkyl.dto.AdvancePaymentDto;
import com.novelerp.alkyl.dto.EmpComplaintFormDto;
import com.novelerp.alkyl.dto.GateEntryLineDto;
import com.novelerp.alkyl.entity.EmpComplaintForm;
import com.novelerp.alkyl.service.EmpComplaintFormService;
import com.novelerp.appbase.util.AppBaseConstant;
import com.novelerp.appcontext.service.impl.AbstractContextServiceImpl;

@Service
public class EmpComplaintFormServiceImpl extends AbstractContextServiceImpl<EmpComplaintForm,EmpComplaintFormDto> implements EmpComplaintFormService{
	
	@Autowired
	private EmpComplaintFormDao empComplaintFormDao;
	
	@PostConstruct
	public void init(){
		
	super.init(EmpComplaintFormService.class, empComplaintFormDao, EmpComplaintForm.class, EmpComplaintFormDto.class);
	setByPassProxy(true);
	}
	
	
	@Override
	@Transactional(propagation=Propagation.REQUIRED)
	public  EmpComplaintFormDto saveempcomplaintDetails(EmpComplaintFormDto formDetails) {
		
		
		if(null==formDetails.getEmpComplaintFormId()){
			
			formDetails=super.save(formDetails);
		}else{
		    updateDto(formDetails);
		}
	
		return formDetails;
	}
	

}
