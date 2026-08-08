
package com.ecommerce.entity;


	import jakarta.persistence.*;

	@Entity
	@Table(name = "orders")
	public class Orders {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String userEmail;
	    private Long productId;
	    private String productName;
	    private double price;
	    private int quantity;
	    private String status;
	    private String paymentMethod;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getUserEmail() {
			return userEmail;
		}
		public void setUserEmail(String userEmail) {
			this.userEmail = userEmail;
		}
		public Long getProductId() {
			return productId;
		}
		public void setProductId(Long productId) {
			this.productId = productId;
		}
		public String getProductName() {
			return productName;
		}
		public void setProductName(String productName) {
			this.productName = productName;
		}
		public double getPrice() {
			return price;
		}
		public void setPrice(double price) {
			this.price = price;
		}
		public int getQuantity() {
			return quantity;
		}
		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public String getPaymentMethod() {
		    return paymentMethod;
		}

		public void setPaymentMethod(String paymentMethod) {
		    this.paymentMethod = paymentMethod;
		}
	    
	    
	

}
