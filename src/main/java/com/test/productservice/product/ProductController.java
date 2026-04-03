package com.test.productservice.product;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alvin.springbootguru.common.service.BaseService;
import com.alvin.springbootguru.common.web.BaseCrudController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController extends BaseCrudController<ProductDto, CreateProductRequest, UpdateProductRequest> {

	private final ProductCrudService productCrudService;

	@Override
	protected BaseService<ProductDto, CreateProductRequest, UpdateProductRequest> service() {
		return productCrudService;
	}
}
