package com.Product.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Product.Entity.ProductEntity;
import com.Product.Service.ProductService;

@RestController
@RequestMapping(value = "/PRODUCT/API")
public class ProductController {
	@Autowired
	ProductService ps;
	@PostMapping(value = "/PROpostAll")     //http://localhost:8585/PRODUCT/API/PROpostAll
	public String postAll(@RequestBody List<ProductEntity> p) {
		return ps.postAll(p);
	}
	@GetMapping(value = "/PROgetAll")   //http://localhost:8585/PRODUCT/API/PROgetAll
	public List<ProductEntity> getAll() {
		return ps.getAll();
	}
	 
}
