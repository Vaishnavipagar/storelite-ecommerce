package com.storelite.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.storelite.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
	
	Optional<User> findByEmail(String email);

}
