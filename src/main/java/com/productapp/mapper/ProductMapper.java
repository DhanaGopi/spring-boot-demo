package com.productapp.mapper;

import org.springframework.stereotype.Component;

import com.productapp.dto.ProductDTO;
import com.productapp.entity.Product;


@Component
public class ProductMapper {
	
	public ProductDTO convertEntityToDTO(Product product) {
		ProductDTO productdto=new ProductDTO();
		productdto.setProductId(product.getProductId());
		productdto.setProductName(product.getProductName());
		productdto.setBrand(product.getBrand());
		productdto.setCategory(product.getCategory());
		productdto.setPrice(product.getPrice());
		return productdto;
		
	}
	
	
	public Product convertdtotoEntity(ProductDTO productdto ) {
		Product product=new Product();
		product.setProductName(productdto.getProductName());
		product.setBrand(productdto.getBrand());
		product.setCategory(productdto.getCategory());
		product.setPrice(productdto.getPrice());
		return product;
	}

}
