package com.example.eCommerceProject.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.eCommerceProject.entity.Product;
import com.example.eCommerceProject.service.ProductService;

@RestController
@RequestMapping("api/versoin1")
@RestControllerAdvice
public class ProductController {

	@Autowired
	private ProductService services;
	
	@PostMapping("/addproduct")
	public String createProduct(@RequestBody Product product)
	{
		return services.createProduct(product);
	}
	
	@GetMapping("/all_products")
	public List<Product> get_Products() {
		return services.getAllProducts();
	}
	
//	@GetMapping("/products/search")
//	public List<Product> SearchProducts(@RequestParam String name, @RequestParam float price)
//	{
//		return services.getProductByName(name,price);
//	}
//	
//	@GetMapping("/products/search/jpql")
//	public List<Product> searchProductsJPQL(@RequestParam String name)
//	{
//		return services.getProductsByNameJPQL(name);
//	}
	
	
//	List<String> products = new ArrayList<>();
//	
//	@GetMapping("/hello")
//	public String getMsg()
//	{
//		return "Hello World..!! from me";
//	}
//	
//	@PostMapping("/products")
//	public String createProduct(@RequestBody String product)
//	{
//		products.add(product);
//		return "Product created";
//	}
//	
//	@GetMapping("/getAllProducts")
//	public List<String> getProducts()
//	{
//		return products;
//	}
//	
//	@PutMapping("/products/{id}")
//	public String updateProduct(@PathVariable int id, @RequestBody String product)
//	{
//		if(id >= 0 && id < products.size())
//		{
//			products.set(id, product);
//			return "Product Updated";
//		}
//		else
//		{
//			return "Product not Found";
//		}
//	}
//	
//	@DeleteMapping("/products")
//	public String deleteProduct(@RequestParam int id)
//	{
//		if(id >=0 && id < products.size())
//			{
//			products.remove(id);
//			return "Product Deleted";
//			}
//		else
//		{
//			return "Product not found";
//		}
//	}
//	
//	@ExceptionHandler(Exception.class)
//	public String handlerException(Exception e)
//	{
//		return "An error occured " + e.getMessage();
//	}
	
	
}
