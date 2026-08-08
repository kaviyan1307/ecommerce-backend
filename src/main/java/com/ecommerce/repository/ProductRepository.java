package com.ecommerce.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface ProductRepository extends JpaRepository<Product, Long> {

	List<Product> findByNameContainingIgnoreCase(String name);


	List<Product> findByPriceBetween(double minPrice, double maxPrice);
	
	Page<Product> findAll(Pageable pageable);
	
	  List<Product> findByCategoryIgnoreCase(String category);
}
