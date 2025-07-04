/**
 * 
 */
package com.novelerp.alkyl.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.novelerp.alkyl.entity.SAPVendorDetailsinPortal;

/**
 * @author Administrator
 *
 */
@Repository
public interface SAPVendorInventoryRepository extends JpaRepository<SAPVendorDetailsinPortal, Long>{

	Optional<SAPVendorDetailsinPortal> findByVendorCode(String vendorCode);

	

}
