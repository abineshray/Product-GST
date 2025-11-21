package com.gst.gstRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.gst.gstEntity.Gst;

public interface GstRepository extends JpaRepository<Gst,Integer>{

	@Query(value = "select tax_percentage from gst.gst_details where gst_hsn_code = ?1", nativeQuery = true)
	Integer getTaxByHsnCode(Integer a);

}
