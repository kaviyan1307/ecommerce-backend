package com.ecommerce.repository;



	import java.util.List;

	import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.entity.Cart;
	

	public interface CartRepository extends JpaRepository<Cart, Long> {

	    List<Cart> findByUserEmail(String userEmail);
	    @Modifying
	    @Transactional
	    void deleteByUserEmail(String userEmail);

	}


