package com.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.entity.Address;
import com.ecommerce.service.AddressService;

@RestController
@RequestMapping("/address")
@CrossOrigin(origins = "http://localhost:5173")
public class AddressController {

    @Autowired
    private AddressService addressService;

    // Add Address
    @PostMapping
    public Address addAddress(@RequestBody Address address) {

        return addressService.addAddress(address);

    }

    // Get Addresses By User Email
    @GetMapping("/{email}")
    public List<Address> getAddresses(@PathVariable String email) {

        return addressService.getAddresses(email);

    }

    // Update Address
    @PutMapping("/{id}")
    public Address updateAddress(
            @PathVariable Long id,
            @RequestBody Address address) {

        return addressService.updateAddress(id, address);

    }

    // Delete Address
    @DeleteMapping("/{id}")
    public void deleteAddress(@PathVariable Long id) {

        addressService.deleteAddress(id);

    }

}