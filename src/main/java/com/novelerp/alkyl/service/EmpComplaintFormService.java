package com.novelerp.alkyl.service;

import java.util.List;

import com.novelerp.alkyl.dto.EmpComplaintFormDto;
import com.novelerp.alkyl.entity.EmpComplaintForm;
import com.novelerp.core.service.CommonService;

public interface EmpComplaintFormService extends CommonService<EmpComplaintForm,EmpComplaintFormDto>{

	EmpComplaintFormDto saveempcomplaintDetails(EmpComplaintFormDto complaintDetails);

}
