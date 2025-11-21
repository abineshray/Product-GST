package com.gst.gstDao;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.gst.gstEntity.Gst;
import com.gst.gstRepository.GstRepository;

@Repository
public class GstDao {

	@Autowired
	GstRepository gr;

	public String postAll(List<Gst> a) {
		gr.saveAll(a);
		return "Posted Successfully";
	}

	public List<Gst> getAll() {
		return gr.findAll();
	}

	public Integer getTaxByHsnCode(Integer a) {
		return gr.getTaxByHsnCode(a);
	}
	
}
