package com.sap.document.sap.rfc.functions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.novelerp.alkyl.dto.AnnexureDto;
import com.novelerp.core.util.DateUtil;


@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Z_RFQ_ANNEXURE", propOrder = {
//    "enqno",
//    "qcfno",
////    "enqtype",
//    "enqdate",
//    "enqdeadline",
//    "purchaseorg",
//    "collectiveno",
    "vendordata",

})

public class ZRFQSAP_Type {
	
	@XmlElement(name = "VendorData", required = true)
    protected List<ZVENDORRFQ_Type> vendordata;
	
	public List<ZVENDORRFQ_Type> getVendordata() {
		return vendordata;
	}
	public void setVendordata(List<ZVENDORRFQ_Type> list) {
		this.vendordata = list;
	}
	

}


