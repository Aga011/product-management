package com.Agaliaga.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Agaliaga.entity.Products;
@Repository
public interface IProductRepository extends JpaRepository<Products, Integer>{

}
