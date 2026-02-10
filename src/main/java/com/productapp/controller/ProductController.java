package com.productapp.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productapp.dto.ProductDTO;

import com.productapp.service.ProductService;

@RestController
@RequestMapping("/product/v1")
public class ProductController {
	
	private final ProductService productService;
	
	
	public ProductController(ProductService productService) {
		super();
		this.productService = productService;
	}

	@PostMapping("/addProduct")
	public ResponseEntity<ProductDTO> addProduct(@RequestBody ProductDTO productdto){
		ProductDTO addeddto=productService.addProduct(productdto);
		return ResponseEntity.status(HttpStatus.CREATED).body(addeddto);
	}
	
	@GetMapping("getProduct/{id}")
	public ResponseEntity<ProductDTO> getById(@PathVariable Integer id){
		ProductDTO dto=productService.getProductById(id);
		return ResponseEntity.
				status(HttpStatus.OK).body(dto);
	}
	
	@PutMapping("/updateProduct/{id}")
	public ResponseEntity<ProductDTO> updateProduct(@PathVariable Integer id,@RequestBody ProductDTO productdto){

		ProductDTO addeddto=productService.updateProduct(id,productdto);
		return ResponseEntity.ok().body(addeddto);
	}
	
	@DeleteMapping("deleteProduct/{id}")
	public ResponseEntity<Void> DeleteProduct(@PathVariable Integer id){
		productService.deleteProduct(id);
		return ResponseEntity.
				status(HttpStatus.NO_CONTENT).build();
	}
	
	

}
