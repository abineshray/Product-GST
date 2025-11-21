package com.product.prodController;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.product.prodEntity.Product;
import com.product.prodService.ProdService;

@RestController
public class ProdController {

	@Autowired
	ProdService ps;
	
	@PostMapping(value = "postAll")
	public String postAll(@RequestBody List<Product> a){
		return ps.postAll(a);
	}
	
	@GetMapping(value = "getAll")
	public List<Product> getAll() {
		return ps.getAll();
	}
}
