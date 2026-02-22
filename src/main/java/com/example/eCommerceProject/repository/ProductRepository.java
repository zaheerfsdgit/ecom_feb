package com.example.eCommerceProject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.eCommerceProject.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	
//	List<Product> findByName(String name);
//	
//	List<Product> findByNameAndPrice(float price);
//	
//	List<Product> findByNameAndPrice(String name, float price);
//	
//	//JPQL
//	@Query("Select p From Product p where p.name = :name")
//	List<Product> findByNameJPQL(@Param("name") String name);
//	
//	//Native Query
//	// Query(value="select *from ecom_products where name = :name", nativeQuery = true)
//	@NativeQuery(value = "Select * From ecom_products where name = :name")
//	List<Product> findByNameNative(@Param("name") String name);
//	
	
}
