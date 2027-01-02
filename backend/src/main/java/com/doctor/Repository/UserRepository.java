package com.doctor.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.doctor.Entities.User;

public interface UserRepository extends JpaRepository<User, Long>{
	List<User> findByName(String name);
	
	List<User> findAll();
	
	Optional<User> findById(Long Id);
	
	
	
	void deleteById(Long Id);
	
		
}
