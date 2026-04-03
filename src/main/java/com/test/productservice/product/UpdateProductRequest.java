package com.test.productservice.product;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProductRequest {

	@Size(max = 255)
	private String name;

	@Size(max = 2000)
	private String description;

	@DecimalMin(value = "0.0", inclusive = true)
	private BigDecimal price;
}
