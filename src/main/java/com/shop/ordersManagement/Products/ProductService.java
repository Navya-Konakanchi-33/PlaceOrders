package com.shop.ordersManagement.Products;

import java.util.List;



public interface ProductService {
	Product addProduct(Product product);

	Product updateProduct(Integer id, Product product);

	Product getProductById(Integer id);

    List<Product> getAllProducts();

}
