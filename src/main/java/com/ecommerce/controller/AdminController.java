package com.ecommerce.controller;

// ===============================
// Imports
// ===============================

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dto.AdminStats;
import com.ecommerce.service.AdminService;

// ===============================
// Admin Controller
// ===============================

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {

    // ===============================
    // Inject Service
    // ===============================

    @Autowired
    private AdminService adminService;

    // ===============================
    // Dashboard Statistics API
    // ===============================

    @GetMapping("/stats")
    public AdminStats getDashboardStats() {

        return adminService.getDashboardStats();

    }

}
