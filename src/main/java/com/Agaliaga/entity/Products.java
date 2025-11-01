package com.Agaliaga.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "product_management")
public class Products {
	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Column(name = "product_name",nullable = false,length = 100)
	private String name;
	@Column(name = "decription",length = 500)
	private String decription;
	private Double price;
	private String category;
	private Boolean inStock;
	@Column(name = "create_at")
	private LocalDateTime createAt;
    
}
