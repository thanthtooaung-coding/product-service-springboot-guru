package com.test.productservice.product;

import java.math.BigDecimal;

import com.alvin.springbootguru.common.dto.BaseDto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto extends BaseDto {

	private String name;
	private String description;
	private BigDecimal price;
}
