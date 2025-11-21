package com.gst.gstController;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.gst.gstEntity.Gst;
import com.gst.gstService.GstService;

@RestController
public class GstController {

	@Autowired
	GstService gs;
	
	@PostMapping(value = "postAll")
	public String postAll(@RequestBody List<Gst> a) {
		return gs.postAll(a);
	}
	
	@GetMapping(value = "getAll")
	public List<Gst> getAll(){
		return gs.getAll();
	}
	
	@GetMapping(value = "getTaxByHsnCode/{a}")
	public Integer getTaxByHsnCode(@PathVariable Integer a) {
		return gs.getTaxByHsnCode(a);
	}
}
