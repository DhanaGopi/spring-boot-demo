package com.productapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.productapp.dto.ProductDTO;
import com.productapp.entity.Product;
import com.productapp.exception.ProductNotFoundException;
import com.productapp.mapper.ProductMapper;
import com.productapp.repository.ProductRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {
	
	private final ProductRepository productrepository;
	
	private final ProductMapper productMapper;
	
//private final	static Logger logger=LoggerFactory.getLogger(ProductServiceImpl.class);

	public ProductServiceImpl(ProductRepository productrepository, ProductMapper productMapper) {
		super();
		this.productrepository = productrepository;
		this.productMapper = productMapper;
	}

	@Override
	public ProductDTO addProduct(ProductDTO productdto) {
		
		 Product product =productMapper.convertdtotoEntity(productdto);
        Product addedProduct=productrepository.save(product);
	
		return productMapper.convertEntityToDTO(addedProduct);
	}

	@Override
	public ProductDTO updateProduct(Integer id,ProductDTO productdto) {
		Product existingProduct=productrepository.findById(id).orElseThrow(()->new ProductNotFoundException("Product not found with this id "+id));
		 existingProduct.setProductName(productdto.getProductName());
		    existingProduct.setBrand(productdto.getBrand());
		    existingProduct.setCategory(productdto.getCategory());
		    existingProduct.setPrice(productdto.getPrice());
	      Product addedProduct=productrepository.save(existingProduct);
		
			return productMapper.convertEntityToDTO(addedProduct);
	}

	@Override
	public void deleteProduct(Integer id) {
	    if (!productrepository.existsById(id)) {
	        throw new ProductNotFoundException("Product not found with id " + id);
	    }
	    productrepository.deleteById(id);
	}

	@Override
	public ProductDTO getProductById(Integer id){
//		logger.info("adding product");
//		logger.warn("adding product");
//		logger.error("adding product");
		log.info("adding product");
		log.warn("adding product");
		log.error("adding product");
		log.debug("adding product");
		log.trace("adding product");
		Product product=productrepository.findById(id).orElseThrow(()->  new ProductNotFoundException("Product not found with id "+id));
		return productMapper.convertEntityToDTO(product);
	}

}
