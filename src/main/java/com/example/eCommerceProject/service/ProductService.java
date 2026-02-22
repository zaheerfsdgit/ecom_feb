package com.example.eCommerceProject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.eCommerceProject.entity.Product;
import com.example.eCommerceProject.repository.ProductRepository;

@Service // vs Component
public class ProductService {

	// Dependency Injection -> Inversion of Control (IoC) 
	
	// 1. Field Injection
	// 2. setter Injection
	// 3. constructor Injection
	
	// Field Injection
	@Autowired
	private ProductRepository repo;
	
	// Constructor Injection
	private ProductRepository repo2;
	public ProductService(ProductRepository repo2)
	{
		this.repo2 = repo2;
	}
	
	public List<Product> getAllProducts()
	{
		return repo2.findAll();
	}
	
	public String createProduct(Product product)
	{
		repo2.save(product);
		return "Product created";
	}
	
//	public List<Product> getProductByName(String name, float price) {
//		return repo2.findByNameAndPrice(name, price);
//	}
//	
//	public List<Product> getProductsByNameJPQL(String name) {
//		return repo2.findByNameJPQL(name);
//	}
}
