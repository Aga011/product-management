package com.Agaliaga.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Agaliaga.entity.Products;
import com.Agaliaga.repository.IProductRepository;
@Service
public class productServicesIMPL implements IProductServices {
	@Autowired
	private IProductRepository productRepository;


	@Override
	public List<Products> saveProducts(List<Products> products) {
		   return productRepository.saveAll(products);

}


	@Override
	public List<Products> getProducts() {
		return productRepository.findAll();
	}


	@Override
	public Products productsById(Integer id) {
		Optional<Products>optional= productRepository.findById(id);
		if (optional.isPresent()) {
			return optional.get();
		}
		return null;
	}


	@Override
	public void deleteProduct(Integer id) {
	Products dbProducts=productsById(id);
		if (dbProducts!=null) {
			productRepository.delete(dbProducts);
		}
	}


	@Override
	public Products updateProducts(Integer id,Products updateProducts) {
	     Products dbProducts=productsById(id);
	     if (dbProducts!=null) {
			dbProducts.setCategory(updateProducts.getCategory());
			dbProducts.setCreateAt(updateProducts.getCreateAt());
			dbProducts.setDecription(updateProducts.getDecription());
			dbProducts.setName(updateProducts.getName());
			dbProducts.setPrice(updateProducts.getPrice());
			
			 return productRepository.save(dbProducts);
		}
		return null;
	}
}











