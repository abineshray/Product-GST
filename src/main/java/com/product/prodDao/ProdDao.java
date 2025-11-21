package com.product.prodDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.product.prodEntity.Product;
import com.product.prodRepository.ProdRepository;

@Repository
public class ProdDao {

	@Autowired
	ProdRepository pr;

	public String postAll(List<Product> a) {
		pr.saveAll(a);
		return "Posted Successfully";
	}

	public List<Product> getAll() {
		return pr.findAll();
	}
}
