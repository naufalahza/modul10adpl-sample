package com.modul10.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.modul10.demo.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
