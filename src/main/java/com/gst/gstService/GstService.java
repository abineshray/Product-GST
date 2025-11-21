package com.gst.gstService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gst.gstDao.GstDao;
import com.gst.gstEntity.Gst;

@Service
public class GstService {

	@Autowired
	GstDao gd;

	public String postAll(List<Gst> a) {
		return gd.postAll(a);
	}

	public List<Gst> getAll() {
		return gd.getAll();
	}

	public Integer getTaxByHsnCode(Integer a) {
		return gd.getTaxByHsnCode(a);
	}
}
