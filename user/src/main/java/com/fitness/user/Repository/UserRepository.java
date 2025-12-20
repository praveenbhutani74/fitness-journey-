package com.fitness.user.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fitness.user.Entity.EUser;

public interface UserRepository extends JpaRepository<EUser, String> {

	Boolean existsByEmail(String email);

}
