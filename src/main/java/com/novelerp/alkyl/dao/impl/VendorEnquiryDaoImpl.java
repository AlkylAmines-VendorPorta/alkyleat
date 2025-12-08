package com.novelerp.alkyl.dao.impl;

import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Repository;

import com.novelerp.alkyl.dao.VendorEnquiryDao;
import com.novelerp.alkyl.dto.BidderFilterDto;
import com.novelerp.alkyl.dto.EnquiryDto;
import com.novelerp.alkyl.dto.QcfFilterDto;
import com.novelerp.alkyl.entity.Enquiry;
import com.novelerp.appbase.util.AppBaseConstant;
import com.novelerp.core.dao.impl.AbstractJpaDAO;
import com.novelerp.eat.dto.BidderDto;
@Repository
public class VendorEnquiryDaoImpl extends AbstractJpaDAO<Enquiry, EnquiryDto> implements VendorEnquiryDao {

	@Override
	public void postConstruct() {
		setClazz(Enquiry.class, EnquiryDto.class);
	}
	@PersistenceContext
	private EntityManager em;
	
	
	
	@Override
	public String getNewEnqNo() {
		String enqPrefix = AppBaseConstant.ENQPREFIX;
		StringBuilder query = new StringBuilder(" SELECT MAX(A.enqNo) FROM Enquiry A ")
				.append(" WHERE A.isActive = 'Y' AND CONCAT(A.enqNo,'') like '" + enqPrefix + "%' ");
		Query q = em.createQuery(query.toString());
		String x = (String) q.getSingleResult();

		if (x == null) {

			x = enqPrefix + "000000";
			String[] y = x.split(enqPrefix);
			String z = y[1];
			int a = Integer.parseInt(z);
			a = a + 1;
			String leftPadded = StringUtils.leftPad("" + a, 7, "0");
			// StringBuilder sb = new StringBuilder();
			// sb.append(x).append(a);
			String finalNo = x + a;
			// return sb.toString();
			return finalNo;
		} else {
			String[] y = x.split(enqPrefix);
			String z = y[1];
			int a = Integer.parseInt(z);
			a = a + 1;
			String leftPadded = StringUtils.leftPad("" + a, 7, "0");
			// String finalNo=x+a;
			// return finalNo;
			StringBuilder sb = new StringBuilder();
			sb.append(enqPrefix).append(leftPadded);
			return sb.toString();
			// String finalNo=y[0]+a;
			// return finalNo;

		}
	}
	
//	@Override
//	public String getNewEnqNo(String Doctype) {
////		String enqPrefix = AppBaseConstant.ENQPREFIX;
//		String enqPrefix="";
//		if(Doctype.equals("ZENG")) {
//			enqPrefix="23";
//		}else if(Doctype.equals("ZPKG")) {
//			enqPrefix="22";
//		}
//		else if(Doctype.equals("ZPRJ")) {
//			enqPrefix="25";
//		}
//		else if(Doctype.equals("ZRAM")) {
//			enqPrefix="21";
//		}
//		else if(Doctype.equals("ZSCH")) {
//			enqPrefix="24";
//		}
//		else if(Doctype.equals("ZSEJ")) {
//			enqPrefix="27";
//		}else if(Doctype.equals("ZSER")) {
//			enqPrefix="26";
//		}
//		
//		StringBuilder query = new StringBuilder(" SELECT MAX(A.enqNo) FROM Enquiry A ")
//				.append(" WHERE A.isActive = 'Y' AND CONCAT(A.enqNo,'') like '" + enqPrefix + "%' ");
//		Query q = em.createQuery(query.toString());
//		String x = (String) q.getSingleResult();
//
//		if (x == null) {
//
//			x = enqPrefix + "0000000";
//			String[] y = x.split(enqPrefix);
//			String z = y[1];
//			int a = Integer.parseInt(z);
//			a = a + 1;
//			String leftPadded = StringUtils.leftPad("" + a, 7, "0");
//			// StringBuilder sb = new StringBuilder();
//			// sb.append(x).append(a);
//			String finalNo = x + a;
//			// return sb.toString();
//			return finalNo;
//		} else {
//			String[] y = x.split(enqPrefix);
//			String z = y[1];
//			int a = Integer.parseInt(z);
//			a = a + 1;
//			String leftPadded = StringUtils.leftPad("" + a, 8, "0");
//			// String finalNo=x+a;
//			// return finalNo;
//			StringBuilder sb = new StringBuilder();
//			sb.append(enqPrefix).append(leftPadded);
//			return sb.toString();
//			// String finalNo=y[0]+a;
//			// return finalNo;
//
//		}
//	}

	
	 public String getEnquiryForNegotiate(){
			
			StringBuilder jpql= new StringBuilder();
			jpql.append(" Select a from Enquiry a ");
			jpql.append(" INNER JOIN FETCH a.createdBy b ");
			jpql.append(" where a.code=' Enq open' order by a.enquiryId desc ");
//			jpql.append(" where a.code='open' order by a.enquiryId desc ");
			return jpql.toString();
		}
	 public String getCloseEnquiry(){
			
			StringBuilder jpql= new StringBuilder();
			jpql.append(" Select a from Enquiry a ");
			jpql.append(" INNER JOIN FETCH a.createdBy b ");
			jpql.append(" where a.code='close' ");
			return jpql.toString();
		}
	 public String getEnquiryForQCF(){
			
			StringBuilder jpql= new StringBuilder();
			jpql.append(" Select a from Enquiry a ");
			jpql.append(" INNER JOIN FETCH a.createdBy b ");
			jpql.append(" Order By a.enquiryId desc ");
			/*jpql.append(" where :currentDate>a.bidEndDate ");*/
			return jpql.toString();
		}
	 
	 public String getEnquiryQCFCount(){
			
			StringBuilder jpql= new StringBuilder();
			jpql.append(" Select a from Enquiry a ");
			jpql.append(" INNER JOIN FETCH a.createdBy b ");
			jpql.append(" where a.qcfNo is not null Order By a.enquiryId desc ");
			/*jpql.append(" where :currentDate>a.bidEndDate ");*/
			return jpql.toString();
		}


//	 public String getBidEnqDetails(){
//			
//			StringBuilder jpql= new StringBuilder();
//			jpql.append(" Select A from Enquiry A ");
//			jpql.append(" LEFT JOIN FETCH A.bidder B ");
//			jpql.append(" LEFT JOIN FETCH A.itemBidList C ");
//			jpql.append(" LEFT JOIN FETCH C.prLine D ");
//			jpql.append(" LEFT JOIN FETCH D.pr E ");
//			jpql.append(" LEFT JOIN FETCH A.partner F ");	
//			jpql.append(" LEFT JOIN FETCH B.createdBy G ");
////			jpql.append(" where B.enqNo=:enqNo ");
//			return jpql.toString();
//		}
	 
	 
	   public List<EnquiryDto> getBidEnqDetails(){
				StringBuilder query = new StringBuilder()
						.append("select distinct(a.t_enquiry_id),e.pr_number, a.qcf_no,a.bid_end_date,f.user_name,f.name,a.value from t_enquiry as a left join t_bidder as b on a.t_enquiry_id=b.t_enquiry_id left join t_item_bid as c on c.t_bidder_id=b.t_bidder_id left join t_pr_line as d on d.t_pr_line_id=c.t_pr_line_id left join t_pr as e on d.t_pr_id=e.t_pr_id left join ad_user as f on f.ad_user_id=a.createdby");
						
				         Query query1 = getEntityManager().createNativeQuery(query.toString());
				         List<EnquiryDto> resultSet = query1.getResultList();
	                    return resultSet;
				
				}

	 
		 public String getEnquirybyEnqID(){
				
				StringBuilder jpql= new StringBuilder();
				jpql.append(" Select a from Enquiry a ");
				jpql.append(" INNER JOIN FETCH a.createdBy b ");
				jpql.append(" LEFT JOIN FETCH b.userDetails c ");
				jpql.append(" LEFT JOIN FETCH b.partner d ");
				jpql.append(" where a.enquiryId=:enquiryId ");
				return jpql.toString();
			}
		 
		 
		 @Override
			//public String getBidderFilterQuery(BidderFilterDto dto) {
			public List<EnquiryDto> getQCFFilterQuery(QcfFilterDto dto) {
				StringBuilder jpql= new StringBuilder();
//				jpql.append(" Select a from Enquiry a ");
//				jpql.append(" INNER JOIN FETCH a.createdBy b ");
//				jpql.append(" LEFT JOIN FETCH b.userDetails c ");
//				jpql.append(" LEFT JOIN FETCH b.partner d ");
				
				jpql.append("select distinct(a.t_enquiry_id),e.pr_number, a.qcf_no,a.bid_end_date,f.user_name,f.name,a.value from t_enquiry as a left join t_bidder as b on a.t_enquiry_id=b.t_enquiry_id left join t_item_bid as c on c.t_bidder_id=b.t_bidder_id left join t_pr_line as d on d.t_pr_line_id=c.t_pr_line_id left join t_pr as e on d.t_pr_id=e.t_pr_id left join ad_user as f on f.ad_user_id=a.createdby");
				String where =  getWhereClause(dto);
		   		jpql.append(where);
//		   		
		   	 Query query1 = getEntityManager().createNativeQuery(jpql.toString());
	//			 Query query = getEntityManager().createQuery(jpql.toString());
				
				 if (dto.getEnqNoFrom() != null && dto.getEnqNoTo() != null) {
					 query1.setParameter("enqNoFrom", dto.getEnqNoFrom());
					 query1.setParameter("enqNoTo", dto.getEnqNoTo());
				    } else if (dto.getEnqNoFrom() != null) {
				    	query1.setParameter("enqNoFrom", dto.getEnqNoFrom());
				    } else if (dto.getEnqNoTo() != null) {
				    	query1.setParameter("enqNoTo", dto.getEnqNoTo());
				    }
	         @SuppressWarnings("unchecked")
			List<EnquiryDto> resultSet = query1.getResultList();
            return resultSet;
		  
		   		
		//return jpql.toString();
		
			}
			private String getWhereClause(QcfFilterDto dto){
		   		StringBuilder where = new StringBuilder();
		 
		   		    where.append(" WHERE a.isactive = 'Y'");
		   		
		   		if(dto.getEnqNoFrom()!=null && dto.getEnqNoTo()!=null){
		   			where.append(" AND a.t_enquiry_id BETWEEN :enqNoFrom AND :enqNoTo ");
		   		}
		   		if(dto.getEnqNoFrom()!=null && dto.getEnqNoTo()==null){
		   			where.append(" AND a.t_enquiry_id =:enqNoFrom ");
		   		}
		   		if(dto.getEnqNoFrom()==null && dto.getEnqNoTo()!=null){
		   			where.append(" AND a.t_enquiry_id =:enqNoTo ");
		   		}
		 
		   
		   		return where.toString();
		 	}
				 
	 
}
