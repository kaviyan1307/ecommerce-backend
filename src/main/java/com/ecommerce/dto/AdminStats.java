package com.ecommerce.dto;

// ===================================
// Dashboard Statistics DTO
// ===================================

public class AdminStats {

    // Total Products
    private long totalProducts;

    // Total Orders
    private long totalOrders;

    // Total Users
    private long totalUsers;

    // Revenue
    private double totalRevenue;

    // ===========================
    // Getters & Setters
    // ===========================

    public long getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(long totalProducts) {
        this.totalProducts = totalProducts;
    }

    public long getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(long totalOrders) {
        this.totalOrders = totalOrders;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(double totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

}