package com.ecommerce.controller;

	import java.util.List;
	import org.springframework.data.domain.Page;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;

	import com.ecommerce.entity.Product;
	import com.ecommerce.service.ProductService;

	@RestController
	@RequestMapping("/products")
	public class ProductController {

	    @Autowired
	    private ProductService productService;

	    @PostMapping
	    public Product addProduct(@RequestBody Product product) {
	        return productService.saveProduct(product);
	    }

	    @GetMapping
	    public List<Product> getAllProducts() {
	        return productService.getAllProducts();
	    }
	    @PutMapping("/{id}")
	    public Product updateProduct(@PathVariable Long id,
	                                 @RequestBody Product product) {
	        return productService.updateProduct(id, product);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteProduct(@PathVariable Long id) {
	        productService.deleteProduct(id);
	        return "Product deleted successfully";
	    }
	    @GetMapping("/search")
	    public List<Product> searchProducts(@RequestParam String name) {
	        return productService.searchProducts(name);
	    }
	    @GetMapping("/filter")
	    public List<Product> filterProducts(
	            @RequestParam double minPrice,
	            @RequestParam double maxPrice) {

	        return productService.filterByPrice(minPrice, maxPrice);
	    }
	 

	    @GetMapping("/page")
	    public Page<Product> getProducts(
	            @RequestParam int page,
	            @RequestParam int size) {

	        return productService.getProducts(page, size);
	    }
	    @GetMapping("/sort")
	    public List<Product> sortProducts(@RequestParam String field) {
	        return productService.sortProducts(field);
	    }
	    

       @GetMapping("/category/{category}")
       public List<Product> getProductsByCategory(@PathVariable String category) {

       return productService.getProductsByCategory(category);

      }
       
    // ===============================
    // Get Product By Id
    // ===============================

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {

        return productService.getProductById(id);

    }
}
	
	

