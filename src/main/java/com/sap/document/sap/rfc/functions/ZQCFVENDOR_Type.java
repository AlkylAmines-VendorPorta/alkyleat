package com.sap.document.sap.rfc.functions;

import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Z_QCF_VENDOR", propOrder = {
    "vendorname",
    "validitydatefrom",
    "validitydateto",
    "incoterms",
    "incodescription",
    "paymentterms",
    "quotationrefno",
    "quotationrefdate",
    "rfqno",
    "freightvalue",
    "pckgfwdvalue",
    "otherchargesvalue",
    "freightcondition",
    "pckgfwdcondition",
    "otherchargescondition",
    "rfqline",
    
    
    
   
})
public class ZQCFVENDOR_Type {
	 @XmlElement(name = "VENDOR_NAME", required = true)
	    protected String vendorname;
	    @XmlElement(name = "VALIDITYDATEFROM", required = true)
	    protected String validitydatefrom;
	    @XmlElement(name = "VALIDITYDATETO", required = true)
	    protected String validitydateto;
	    @XmlElement(name = "INCOTERMS", required = true)
	    protected String incoterms;
	    @XmlElement(name = "INCODESCRIPTION", required = true)
	    protected String incodescription;
	    @XmlElement(name = "PAYMENTTERMS", required = true)
	    protected String paymentterms;
	    @XmlElement(name = "QUOTATIONREFNO", required = true)
	    protected String quotationrefno;
	    @XmlElement(name = "QUOTATIONREFDATE", required = true)
	    protected String quotationrefdate;
	    @XmlElement(name = "RFQNO", required = true)
	    protected String rfqno;
	    @XmlElement(name = "FREIGHTVALUE", required = true)
	    protected String freightvalue;
	    @XmlElement(name = "FREIGHTCONDITION", required = true)
	    protected String freightcondition;
	    @XmlElement(name = "PCKGFWDVALUE", required = true)
	    protected String pckgfwdvalue;
	    @XmlElement(name = "PCKGFWDCONDITION", required = true)
	    protected String pckgfwdcondition;
	    @XmlElement(name = "OTHERCHARGESVALUE", required = true)
	    protected String otherchargesvalue;
	    @XmlElement(name = "OTHERCHARGESCONDITION", required = true)
	    protected String otherchargescondition;
	 @XmlElement(name = "RFQLINE", required = true)
	    protected List<ZQCFRFQLINE_Type> rfqline;
	   
	

	public String getVendorname() {
		return vendorname;
	}

	public void setVendorname(String vendorname) {
		this.vendorname = vendorname;
	}
	
	public String getValiditydatefrom() {
		return validitydatefrom;
	}

	public String getValiditydateto() {
		return validitydateto;
	}

	public void setValiditydatefrom(String validitydatefrom) {
		this.validitydatefrom = validitydatefrom;
	}

	public void setValiditydateto(String validitydateto) {
		this.validitydateto = validitydateto;
	}
	
	

	public String getIncoterms() {
		return incoterms;
	}

	public void setIncoterms(String incoterms) {
		this.incoterms = incoterms;
	}

	
	public String getIncodescription() {
		return incodescription;
	}

	public void setIncodescription(String incodescription) {
		this.incodescription = incodescription;
	}

	
	
	public String getPaymentterms() {
		return paymentterms;
	}

	public void setPaymentterms(String paymentterms) {
		this.paymentterms = paymentterms;
	}

	public String getQuotationrefno() {
		return quotationrefno;
	}

	public String getQuotationrefdate() {
		return quotationrefdate;
	}

	public void setQuotationrefno(String quotationrefno) {
		this.quotationrefno = quotationrefno;
	}

	public void setQuotationrefdate(String quotationrefdate) {
		this.quotationrefdate = quotationrefdate;
	}

	
	
	public String getRfqno() {
		return rfqno;
	}

	public void setRfqno(String rfqno) {
		this.rfqno = rfqno;
	}

	public List<ZQCFRFQLINE_Type> getRfqline() {
		return rfqline;
	}

	public void setRfqline(List<ZQCFRFQLINE_Type> rfqline) {
		this.rfqline = rfqline;
	}

	public String getFreightvalue() {
		return freightvalue;
	}

	public void setFreightvalue(String freightvalue) {
		this.freightvalue = freightvalue;
	}

	public String getPckgfwdvalue() {
		return pckgfwdvalue;
	}

	public void setPckgfwdvalue(String pckgfwdvalue) {
		this.pckgfwdvalue = pckgfwdvalue;
	}

	public String getOtherchargesvalue() {
		return otherchargesvalue;
	}

	public void setOtherchargesvalue(String otherchargesvalue) {
		this.otherchargesvalue = otherchargesvalue;
	}

	public String getFreightcondition() {
		return freightcondition;
	}

	public void setFreightcondition(String freightcondition) {
		this.freightcondition = freightcondition;
	}

	public String getPckgfwdcondition() {
		return pckgfwdcondition;
	}

	public void setPckgfwdcondition(String pckgfwdcondition) {
		this.pckgfwdcondition = pckgfwdcondition;
	}

	public String getOtherchargescondition() {
		return otherchargescondition;
	}

	public void setOtherchargescondition(String otherchargescondition) {
		this.otherchargescondition = otherchargescondition;
	}


	 
	 

}
