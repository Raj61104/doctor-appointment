package com.doctor.Service;

import java.util.List;
import java.util.Optional;

import com.doctor.DTO.UpdateUserDTO;
import com.doctor.DTO.addDTO;
import com.doctor.Entities.User;

public interface UserService {
	List<User> findByName(String name);
	List<User> findAll();
	Optional<User> findById(Long Id);
	
	
	
	void deleteById(Long Id);
	
	
	User addUser(addDTO add);
	
	
    String updateUser(Long userId, UpdateUserDTO dto);

}
