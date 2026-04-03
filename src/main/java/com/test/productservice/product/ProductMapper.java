package com.test.productservice.product;

import org.springframework.stereotype.Component;

import com.alvin.springbootguru.common.mapper.BaseMapper;

@Component
public class ProductMapper implements BaseMapper<Product, ProductDto> {

	@Override
	public ProductDto toDto(Product entity) {
		ProductDto dto = new ProductDto();
		dto.setId(entity.getId());
		dto.setCreatedAt(entity.getCreatedAt());
		dto.setUpdatedAt(entity.getUpdatedAt());
		dto.setName(entity.getName());
		dto.setDescription(entity.getDescription());
		dto.setPrice(entity.getPrice());
		return dto;
	}
}
