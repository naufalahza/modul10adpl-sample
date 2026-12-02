package com.modul10.demo.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nama;
	private String email;

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnoreProperties("user")
	private List<Product> products = new ArrayList<>();

	public User() {}

	public User(String nama, String email) {
		this.nama = nama;
		this.email = email;
	}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getNama() { return nama; }
	public void setNama(String nama) { this.nama = nama; }
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	public List<Product> getProducts() { return products; }
	public void setProducts(List<Product> products) { this.products = products; }
}
