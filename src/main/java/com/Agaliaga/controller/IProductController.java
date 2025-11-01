package com.Agaliaga.controller;

import java.util.List;

import com.Agaliaga.entity.Products;

public interface IProductController {
	public List<Products> saveProducts(List<Products> products);
	public List<Products> getProducts();
	public Products productsById(Integer id);
	public void deleteProducts(Integer id);
	public Products updateProducts(Integer id,Products updateProducts);
}
