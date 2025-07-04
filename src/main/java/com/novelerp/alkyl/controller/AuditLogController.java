package com.novelerp.alkyl.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.novelerp.alkyl.dao.AuditLogDao;
import com.novelerp.alkyl.dto.ASNReadDto;
import com.novelerp.alkyl.dto.AdvanceShipmentNoticeLineDto;
import com.novelerp.alkyl.dto.AnnexureDto;
import com.novelerp.alkyl.dto.AuditLogDto;
import com.novelerp.alkyl.dto.AuditLogReadDto;
import com.novelerp.alkyl.entity.AuditLog;
import com.novelerp.alkyl.service.AuditLogService;
import com.novelerp.core.dto.CustomResponseDto;

@Controller
@RequestMapping("/rest")
public class AuditLogController {

	@Autowired
	private AuditLogService auditLogService;
	
	@Autowired
	private AuditLogDao auditLogdao;
	
	@PostMapping(value="/getLog/{uniqueCode}")
	public @ResponseBody CustomResponseDto getLog(@PathVariable("uniqueCode") String uniqueCode){
		CustomResponseDto resp=new CustomResponseDto();
		List<AuditLogDto> logs = new ArrayList<>();
		logs=auditLogdao.getAuditLog(uniqueCode);
		
		resp.addObject("logList", logs);
		return resp;
		
	}
	
	
	@PostMapping(value = "/getLogReport")
	public @ResponseBody CustomResponseDto getLogReport(@RequestBody AuditLogReadDto dto) {
		
		CustomResponseDto resp=new CustomResponseDto();
		List<AuditLogDto> logs = new ArrayList<>();
		Map<String, Object> params = new HashMap<String, Object>();
		
		if(dto.getPeriodFrom()!=null && dto.getPeriodTo()!=null){

		params.put("periodFrom", dto.getStartAuditDateFrom());
		dto.setPeriodFrom(dto.getStartAuditDateFrom());
		params.put("periodTo", dto.getLastAuditDateTo());
		dto.setPeriodTo(dto.getLastAuditDateTo());
	}
		
		if(dto.getPeriodFrom()!=null && dto.getPeriodTo()==null){
			
		params.put("periodFrom", dto.getStartAuditDateFrom());
	    params.put("periodTo", dto.getLastAuditDateFrom());	
	    dto.setPeriodFrom(dto.getStartAuditDateFrom());
	    dto.setPeriodTo(dto.getLastAuditDateFrom());
   }
		
		if(dto.getPeriodFrom()==null && dto.getPeriodTo()!=null){
		params.put("periodFrom", dto.getStartAuditDateTo());
	    params.put("periodTo", dto.getLastAuditDateTo());
	    dto.setPeriodFrom(dto.getStartAuditDateTo());
	    dto.setPeriodTo(dto.getLastAuditDateTo());
	}
		
		
		logs=auditLogdao.getAuditReport(dto);
		
		resp.addObject("logList", logs);
		return resp;
		// return new CustomResponseDto("AsnReportList", asnreport);
	}
	

		
}
