package com.product.prodService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.product.prodDao.ProdDao;
import com.product.prodEntity.Product;

@Service
public class ProdService {

	@Autowired
	ProdDao pd;

	public String postAll(List<Product> a) {
		return pd.postAll(a);
	}

	public List<Product> getAll() {
		return pd.getAll();
	}
}
