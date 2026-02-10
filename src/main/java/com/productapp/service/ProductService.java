package com.productapp.service;

import com.productapp.dto.ProductDTO;


public interface ProductService {
	
	 ProductDTO addProduct(ProductDTO productdto);
	 
	 ProductDTO updateProduct(Integer id,ProductDTO productdto);
	 
	 void deleteProduct(Integer id);
	 
	ProductDTO getProductById(Integer id) ;
	 
	 

}
