package com.Agaliaga.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Agaliaga.entity.Products;
import com.Agaliaga.services.IProductServices;
@RestController
@RequestMapping(path = "/rest/api/product")
public class productContrellerIMPL implements IProductController {
	@Autowired
	private IProductServices productServices;
    @PostMapping(path = "/save")
	@Override
	public List<Products> saveProducts(@RequestBody List<Products> products) {
		return productServices.saveProducts(products);
	}
    @GetMapping(path = "/get")
	@Override
	public List<Products> getProducts() {
		return productServices.getProducts();
		
	}
    @GetMapping(path = "/get/{id}")
	@Override
	public Products productsById(@PathVariable(name = "id") Integer id) {
		
	   return productServices.productsById(id);
	}
    @DeleteMapping(path = "/delete/{id}")
	@Override
	public void deleteProducts(@PathVariable(name = "id") Integer id) {
    	productServices.deleteProduct(id);
		
	}
    @PutMapping(path = "/update/{id}")
	@Override
	public Products updateProducts(@PathVariable(name = "id") Integer id, Products updateProducts) {
		
		return productServices.updateProducts(id, updateProducts);
	}

}





