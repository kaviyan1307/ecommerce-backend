package com.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.Address;
import com.ecommerce.repository.AddressRepository;

@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    // Add Address
    public Address addAddress(Address address) {

        return addressRepository.save(address);

    }

    // Get All Addresses of User
    public List<Address> getAddresses(String userEmail) {

        return addressRepository.findByUserEmail(userEmail);

    }

    // Update Address
    public Address updateAddress(Long id, Address updatedAddress) {

        Address address = addressRepository.findById(id).orElse(null);

        if (address != null) {

            address.setFullName(updatedAddress.getFullName());
            address.setPhone(updatedAddress.getPhone());
            address.setStreet(updatedAddress.getStreet());
            address.setCity(updatedAddress.getCity());
            address.setState(updatedAddress.getState());
            address.setPincode(updatedAddress.getPincode());
            address.setCountry(updatedAddress.getCountry());
            address.setDefault(updatedAddress.isDefault());

            return addressRepository.save(address);

        }

        return null;

    }

    // Delete Address
    public void deleteAddress(Long id) {

        addressRepository.deleteById(id);

    }

}