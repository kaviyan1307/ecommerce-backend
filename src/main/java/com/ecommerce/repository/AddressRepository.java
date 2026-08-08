package com.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

    List<Address> findByUserEmail(String userEmail);

}
