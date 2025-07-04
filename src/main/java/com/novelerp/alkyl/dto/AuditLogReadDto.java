package com.novelerp.alkyl.dto;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import com.novelerp.core.util.DateUtil;

public class AuditLogReadDto {
	@DateTimeFormat(pattern = DateUtil.DEFAULT_DATE_FORMAT)
	private Date periodFrom;
	@DateTimeFormat(pattern = DateUtil.DEFAULT_DATE_FORMAT)
	private Date periodTo;
	private String updatedByName;
	
	
	public Date getLastAuditDateFrom() {
		 LocalDateTime localDateTime = dateToLocalDateTime(periodFrom);
		    LocalDateTime endOfDay = localDateTime.with(LocalTime.MAX);
		    return localDateTimeToDate(endOfDay);
	}
	
	public Date getStartAuditDateFrom() {
		 LocalDateTime localDateTime = dateToLocalDateTime(periodFrom);
		    LocalDateTime startOfDay = localDateTime.with(LocalTime.MIN);
		    return localDateTimeToDate(startOfDay);
	}
	
	public Date getLastAuditDateTo() {
		 LocalDateTime localDateTime = dateToLocalDateTime(periodTo);
		    LocalDateTime endOfDay = localDateTime.with(LocalTime.MAX);
		    return localDateTimeToDate(endOfDay);
	}
	
	public Date getStartAuditDateTo() {
		 LocalDateTime localDateTime = dateToLocalDateTime(periodTo);
		    LocalDateTime startOfDay = localDateTime.with(LocalTime.MIN);
		    return localDateTimeToDate(startOfDay);
	}
	
	private static LocalDateTime dateToLocalDateTime(Date date) {
	    return LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault());
	}

	private static Date localDateTimeToDate(LocalDateTime localDateTime) {
	    return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
	}

	public Date getPeriodFrom() {
		return periodFrom;
	}

	public Date getPeriodTo() {
		return periodTo;
	}

	public void setPeriodFrom(Date periodFrom) {
		this.periodFrom = periodFrom;
	}

	public void setPeriodTo(Date periodTo) {
		this.periodTo = periodTo;
	}
	
	

	public String getUpdatedByName() {
		return updatedByName;
	}

	public void setUpdatedByName(String updatedByName) {
		this.updatedByName = updatedByName;
	}

	@Override
	public String toString() {
		return "AuditLogReadDto [periodFrom=" + periodFrom + ", periodTo=" + periodTo + ", updatedByName="
				+ updatedByName + "]";
	}


	
	
	
	
}
