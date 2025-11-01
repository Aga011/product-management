package com.Agaliaga.services;

import java.util.List;

import com.Agaliaga.entity.Products;

public interface IProductServices {
	public List<Products> saveProducts(List<Products> products);
	public List<Products> getProducts();
	public Products productsById(Integer id);
	public void deleteProduct(Integer id);
	public Products updateProducts(Integer id,Products updateProducts);

}
