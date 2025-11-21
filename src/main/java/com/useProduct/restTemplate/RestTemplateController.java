package com.useProduct.restTemplate;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.useProduct.pojoProduct.PojoProduct;

@RestController
public class RestTemplateController {

	@Autowired
	RestTemplate rt;
	
	@GetMapping(value = "getAllProduct")
	public List<PojoProduct> getAllProduct() {
		
		String url1 = "http://localhost:8085/getAll";
		String url2 = "http://localhost:8086/getTaxByHsnCode/";
		
		List<PojoProduct> x = rt.exchange(url1, HttpMethod.GET, null, new ParameterizedTypeReference<List<PojoProduct>>(){}).getBody();
		
		x.forEach(a->{
			int b = rt.exchange(url2+a.getProductHsnCode(), HttpMethod.GET, null, Integer.class).getBody();
			a.setProductPrice(a.getProductPrice() + a.getProductPrice() * b/100);
		});
		return x;
	}
	
}
