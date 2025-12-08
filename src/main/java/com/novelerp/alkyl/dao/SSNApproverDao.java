package com.novelerp.alkyl.dao;


import java.util.List;

import com.novelerp.alkyl.dto.SSNApproverDto;
import com.novelerp.alkyl.entity.SSNApprover;
import com.novelerp.core.dao.CommonDao;

public interface SSNApproverDao extends CommonDao<SSNApprover, SSNApproverDto>{

	List<SSNApproverDto> getssnApproverList();

}
