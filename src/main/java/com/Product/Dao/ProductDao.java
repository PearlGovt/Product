package com.Product.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Jpa.Repository.ProductRepository;
import com.Product.Entity.ProductEntity;

@Repository
public class ProductDao {
	@Autowired
	ProductRepository pr;

	public String postAll(List<ProductEntity> p) {
		pr.saveAll(p);
		return "Product Saved Successfull";
	}

	public List<ProductEntity> getAll() {
		return pr.findAll();
	}
}
