package com.storelite.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String title;

	    private String description;

	    private Double price;

	    private Integer stock;

	    private String imageUrl;
	    
	    private Double rating;

	    public Product() {
	    }

		public Product(Long id, String title, String description, Double price, Integer stock, String imageUrl,double rating) {
			
			this.id = id;
			this.title = title;
			this.description = description;
			this.price = price;
			this.stock = stock;
			this.imageUrl = imageUrl;
			this.rating=rating;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public Double getPrice() {
			return price;
		}

		public void setPrice(Double price) {
			this.price = price;
		}

		public Integer getStock() {
			return stock;
		}

		public void setStock(Integer stock) {
			this.stock = stock;
		}

		public String getImageUrl() {
			return imageUrl;
		}

		public void setImageUrl(String imageUrl) {
			this.imageUrl = imageUrl;
		}
	    
		public Double getRating() {
		    return rating;
		}

		public void setRating(Double rating) {
		    this.rating = rating;
		}
	    

}
