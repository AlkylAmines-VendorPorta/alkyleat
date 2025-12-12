package com.novelerp.alkyl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.novelerp.alkyl.dto.AdvancePaymentDto;
import com.novelerp.alkyl.dto.EmpComplaintFormDto;
import com.novelerp.alkyl.service.EmpComplaintFormService;
import com.novelerp.core.dto.CustomResponseDto;
import com.novelerp.core.dto.Errors;

@Controller
@RequestMapping("/rest")
public class EmpComplaintFormController {
	
	@Autowired
	private EmpComplaintFormService empcomplainService;
	
	@PostMapping(value = "/saveEmpComplaint")
	public @ResponseBody CustomResponseDto saveEmpComplaint(@RequestBody EmpComplaintFormDto complaintDetails) {
		
		try {
			
			Errors errors = new Errors();
			CustomResponseDto respN = new CustomResponseDto();
			
		
			if(errors.getErrorCount()>0){
				return new CustomResponseDto(false, errors.getErrorString());
			}
			
			
			complaintDetails=empcomplainService.saveempcomplaintDetails(complaintDetails);
//			empcomplainService.sendMailforApproval(complaintDetails);
			
			CustomResponseDto resp =new CustomResponseDto(true, "Form Submitted SuccessFully");
			resp.addObject("complaintDetails", complaintDetails);
			return resp;
					
				}catch(Exception ex){
					ex.printStackTrace();
					return new CustomResponseDto(false, ex.getMessage());
				}
				
				
		
			}

}
