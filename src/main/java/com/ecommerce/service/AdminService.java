package com.ecommerce.service;

// ================================
// Imports
// ================================

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.AdminStats;
import com.ecommerce.entity.Orders;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.UserRepository;

// ================================
// Service Class
// ================================

@Service
public class AdminService {

    // ================================
    // Inject Repositories
    // ================================

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    // ================================
    // Get Dashboard Statistics
    // ================================

    public AdminStats getDashboardStats() {

        // Create DTO Object
        AdminStats stats = new AdminStats();

        // Total Products
        stats.setTotalProducts(productRepository.count());

        // Total Orders
        stats.setTotalOrders(orderRepository.count());

        // Total Users
        stats.setTotalUsers(userRepository.count());

        // Calculate Revenue
        double revenue = 0;

        for (Orders order : orderRepository.findAll()) {

            revenue += order.getPrice() * order.getQuantity();

        }

        stats.setTotalRevenue(revenue);

        return stats;

    }

}