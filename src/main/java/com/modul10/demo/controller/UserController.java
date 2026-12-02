package com.modul10.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.modul10.demo.model.Product;
import com.modul10.demo.model.User;
import com.modul10.demo.service.ProductService;
import com.modul10.demo.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	private final UserService service;
	private final ProductService productService;

	public UserController(UserService service, ProductService productService) {
		this.service = service;
		this.productService = productService;
	}

	@GetMapping
	public List<User> getAll() { return service.getAllUsers(); }

	@GetMapping("/{id}")
	public ResponseEntity<User> getById(@PathVariable("id") Long id) {
		return service.getUserById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<User> create(@RequestBody User user) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.saveUser(user));
	}

	@PutMapping("/{id}")
	public ResponseEntity<User> update(@PathVariable("id") Long id, @RequestBody User details) {
		User updated = service.updateUser(id, details);
		return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
		return service.deleteUser(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
	}

	// Produk milik user
	@GetMapping("/{id}/products")
	public ResponseEntity<List<Product>> getProducts(@PathVariable("id") Long id) {
		return service.getUserById(id).map(u -> ResponseEntity.ok(u.getProducts()))
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping("/{id}/products")
	public ResponseEntity<Product> addProduct(@PathVariable("id") Long id, @RequestBody Product product) {
		Product saved = productService.saveProductForUser(id, product);
		return saved != null ? ResponseEntity.status(HttpStatus.CREATED).body(saved)
				: ResponseEntity.notFound().build();
	}
}
