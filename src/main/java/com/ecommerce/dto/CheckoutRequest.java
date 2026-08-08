package com.ecommerce.dto;

import java.util.List;

public class CheckoutRequest {

    private String userEmail;
    private Long addressId;
    private List<Long> selectedCartIds;
    private String paymentMethod;

    public CheckoutRequest() {
    }

    public CheckoutRequest(String userEmail, Long addressId) {
        this.userEmail = userEmail;
        this.addressId = addressId;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Long getAddressId() {
        return addressId;
    }

    public void setAddressId(Long addressId) {
        this.addressId = addressId;
    }
    
    public List<Long> getSelectedCartIds() {
        return selectedCartIds;
    }

    public void setSelectedCartIds(List<Long> selectedCartIds) {
        this.selectedCartIds = selectedCartIds;
    }
    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}