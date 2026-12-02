package com.modul10.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.modul10.demo.model.Product;
import com.modul10.demo.service.ProductService;

import java.util.List; 
import java.util.Optional;

@RestController 
@RequestMapping("/products") 
public class ProductController {
	private final ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	@GetMapping
	public List<Product> getAll() { 
		return service.getAllProducts();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Product> getById(@PathVariable("id") Long id) { 
		Optional<Product> product = service.getProductById(id);
		return product.map(ResponseEntity::ok).orElseGet(() -> 
		ResponseEntity.notFound().build());
	}
	@PostMapping
	public Product create(@RequestBody Product product) { 
		return service.saveProduct(product);
	}
	@PutMapping("/{id}")
	public ResponseEntity<Product> update(@PathVariable("id") Long id, @RequestBody Product productDetails) {
		Product updatedProduct = service.updateProduct(id, productDetails); 
		return updatedProduct != null ? ResponseEntity.ok(updatedProduct) : ResponseEntity.notFound().build();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) { 
		service.deleteProduct(id);
		return ResponseEntity.noContent().build();
	}
}
