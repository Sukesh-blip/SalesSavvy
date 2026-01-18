package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.JWTToken;

@Repository
public interface JWTTokenRepository extends JpaRepository<JWTToken, Integer>{

	@Query("SELECT t FROM JWTToken t WHERE t.user.user_id = :user_id")
	JWTToken findByUserld (@Param("userId") int userld);
}
