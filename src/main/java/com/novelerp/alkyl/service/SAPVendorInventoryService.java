package com.novelerp.alkyl.service;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.novelerp.alkyl.dao.SAPVendorInventoryRepository;
import com.novelerp.alkyl.entity.SAPVendorDetailsinPortal;


@Service
public class SAPVendorInventoryService {
	@Autowired
	private SAPVendorInventoryRepository repo;
	
	
	 public SAPVendorDetailsinPortal saveVendor(SAPVendorDetailsinPortal vendor) {
		 
		 Optional<SAPVendorDetailsinPortal> existingProduct = repo.findByVendorCode(vendor.getVendorCode());
		 if (existingProduct.isPresent()) {
			 SAPVendorDetailsinPortal productToUpdate = existingProduct.get();
			 productToUpdate.setVendorName(vendor.getVendorName());
			 productToUpdate.setVendorAddress(vendor.getVendorAddress());
			 return repo.save(productToUpdate);
		 }
		 else {
		    return repo.save(vendor);
	    }

	 }
}
