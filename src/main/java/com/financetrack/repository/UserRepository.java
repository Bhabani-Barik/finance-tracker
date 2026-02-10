package com.financetrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financetrack.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	public User findByEmail(String email);

}
