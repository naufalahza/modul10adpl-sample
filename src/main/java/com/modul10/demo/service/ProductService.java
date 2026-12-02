package com.modul10.demo.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.modul10.demo.model.Product;
import com.modul10.demo.model.User;
import com.modul10.demo.repository.ProductRepository;
import com.modul10.demo.repository.UserRepository;

import java.util.List; 
import java.util.Optional;

@Service
public class ProductService {
	
	private final ProductRepository repository;
	private final UserRepository userRepository;

	public ProductService(ProductRepository repository, UserRepository userRepository) {
		this.repository = repository;
		this.userRepository = userRepository;
	}
	
	public List<Product> getAllProducts() { 
		return repository.findAll();
	}
	public Optional<Product> getProductById(Long id) { 
		return repository.findById(id);
	}
	public Product saveProduct(Product product) { 
		product.setId(null);
		product.setUser(resolveUser(product.getUser()));
		return repository.save(product);
	}
	public Product saveProductForUser(Long userId, Product product) {
		return userRepository.findById(userId).map(u -> {
			product.setId(null);
			product.setUser(u);
			return repository.save(product);
		}).orElse(null);
	}
	public Product updateProduct(Long id, Product productDetails) { 
		return repository.findById(id).map(product -> {
			product.setName(productDetails.getName()); 
			product.setPrice(productDetails.getPrice()); 
			if (productDetails.getUser() != null) {
				product.setUser(resolveUser(productDetails.getUser()));
			}
			return repository.save(product);
		}).orElse(null);
	}
	public void deleteProduct(Long id) {
		repository.deleteById(id);
	}

	private User resolveUser(User u) {
		if (u == null || u.getId() == null) return null;
		return userRepository.findById(u.getId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "User tidak ditemukan"));
	}
}
