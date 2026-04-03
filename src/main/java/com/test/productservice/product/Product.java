package com.test.productservice.product;

import java.math.BigDecimal;

import com.alvin.springbootguru.common.persistence.MasterEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "products")
@Getter
@Setter
public class Product extends MasterEntity {

	@Column(nullable = false, length = 255)
	private String name;

	@Column(length = 2000)
	private String description;

	@Column(nullable = false, precision = 19, scale = 2)
	private BigDecimal price;
}
