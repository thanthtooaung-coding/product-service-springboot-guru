package com.test.productservice.product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.alvin.springbootguru.common.mapper.BaseMapper;
import com.alvin.springbootguru.common.service.BaseServiceImpl;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductCrudService extends BaseServiceImpl<Product, ProductDto, CreateProductRequest, UpdateProductRequest> {

	private final ProductRepository productRepository;
	private final ProductMapper productMapper;

	@Override
	protected JpaRepository<Product, Long> repository() {
		return productRepository;
	}

	@Override
	protected BaseMapper<Product, ProductDto> mapper() {
		return productMapper;
	}

	@Override
	protected Product createEntity(CreateProductRequest request) {
		Product product = new Product();
		product.setName(request.name());
		product.setDescription(request.description());
		product.setPrice(request.price());
		return product;
	}

	@Override
	protected void updateEntity(Product entity, UpdateProductRequest request) {
		if (request.getName() != null) {
			entity.setName(request.getName());
		}
		if (request.getDescription() != null) {
			entity.setDescription(request.getDescription());
		}
		if (request.getPrice() != null) {
			entity.setPrice(request.getPrice());
		}
	}
}
