package com.shop.ordersManagement.Products;

import java.util.List;

import org.springframework.stereotype.Service;

import com.shop.ordersManagement.Exception.ResourceNotFoundException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
 * ProductImpl provides implementation for 
 * adding new products
 * updating existing products and their stock based on orders place
 * getting single product & multiple product details
 */

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{
	
	private final ProductRepo productRepo;

	@Override
	public Product addProduct(Product product) {
		 return productRepo.save(product);
	}

	@Override
	@Transactional
	public Product updateProduct(Integer id, Product product) {
		Product existingproduct = productRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Product doesn't Exists with Id:"+id));
		
		existingproduct.setName(product.getName());
		existingproduct.setPrice(product.getPrice());
		existingproduct.setStock(product.getStock());
		log.info("updating Product is successful:", existingproduct.toString());

		return existingproduct;
	}

	@Override
	public Product getProductById(Integer id) {
		 return productRepo.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
	}

	@Override
	public List<Product> getAllProducts() {
	    List<Product> products = productRepo.findAll();
	    if (products.isEmpty()) {
	        throw new ResourceNotFoundException("No products found in the catalog");
	    }
	    log.info("Number of products added: "+ products.size() );

	    return products;
	}

}
