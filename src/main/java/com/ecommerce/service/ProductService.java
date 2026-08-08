package com.ecommerce.service;


	import java.util.List;
	import org.springframework.data.domain.Sort;
	import org.springframework.data.domain.Page;
	import org.springframework.data.domain.PageRequest;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Service;

	import com.ecommerce.entity.Product;
	import com.ecommerce.repository.ProductRepository;

	@Service
	public class ProductService {

	    @Autowired
	    private ProductRepository productRepository;

	    public Product saveProduct(Product product) {
	        return productRepository.save(product);
	    }

	    public List<Product> getAllProducts() {
	        return productRepository.findAll();
	    }
	    
	    //update 
	    public Product updateProduct(Long id, Product product) {
	        Product existing = productRepository.findById(id).orElseThrow();

	        existing.setName(product.getName());
	        existing.setPrice(product.getPrice());
	        existing.setQuantity(product.getQuantity());

	        return productRepository.save(existing);
	    }

	    public void deleteProduct(Long id) {
	        productRepository.deleteById(id);
	    }
	    //searchProduct
	    public List<Product> searchProducts(String name) {
	        return productRepository.findByNameContainingIgnoreCase(name);
	    }
	     //filterByPrice
	        
	        public List<Product> filterByPrice(double minPrice, double maxPrice) {
	            return productRepository.findByPriceBetween(minPrice, maxPrice);
	        }
	        
	        public Page<Product> getProducts(int page, int size) {
	            return productRepository.findAll(PageRequest.of(page, size));
	        }
	        

	        public List<Product> sortProducts(String field) {
	            return productRepository.findAll(Sort.by(field));
	        }
	        
	     // =============================
	     // Get Products By Category
	     // =============================

	     public List<Product> getProductsByCategory(String category) {

	         return productRepository.findByCategoryIgnoreCase(category);

	     }
	     
	  // ===============================
	  // Get Product By Id
	  // ===============================

	  public Product getProductById(Long id) {

	      return productRepository.findById(id).orElseThrow();

	  }
	    
	}


