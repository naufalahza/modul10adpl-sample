package com.modul10.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.modul10.demo.model.User;
import com.modul10.demo.repository.UserRepository;

@Service
public class UserService {
	private final UserRepository repository;

	public UserService(UserRepository repository) {
		this.repository = repository;
	}

	public List<User> getAllUsers() { return repository.findAll(); }

	public Optional<User> getUserById(Long id) { return repository.findById(id); }

	public User saveUser(User user) {
		user.setId(null);
		user.setProducts(new ArrayList<>());
		return repository.save(user);
	}

	public User updateUser(Long id, User details) {
		return repository.findById(id).map(user -> {
			user.setNama(details.getNama());
			user.setEmail(details.getEmail());
			return repository.save(user);
		}).orElse(null);
	}

	public boolean deleteUser(Long id) {
		if (!repository.existsById(id)) return false;
		repository.deleteById(id);
		return true;
	}
}
