package com.doctor.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.doctor.DTO.UpdateUserDTO;
import com.doctor.DTO.addDTO;
import com.doctor.Entities.User;
import com.doctor.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class UserServiceImpl implements UserService{
	private final UserRepository userRepository;

	@Override
	public List<User> findByName(String name) {
		// TODO Auto-generated method stub
		return userRepository.findByName(name);
	}

	@Override
	public List<User> findAll() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	@Override
	public Optional<User> findById(Long Id) {
		// TODO Auto-generated method stub
		return userRepository.findById(Id);
	}
	
	
	

	@Override
	public void deleteById(Long Id) {
		// TODO Auto-generated method stub
		userRepository.deleteById(Id);
	}

	@Override
	public User addUser(addDTO add) {
	    User user = new User();

	    user.setName(add.name());
	    user.setEmail(add.email());
	    user.setPasswordHash(add.password());
	    user.setPhoneNo(add.phoneNo());
	    user.setRole(add.role());

	    return userRepository.save(user);
	}
	
	
	
	

	public String updateUser(Long userId, UpdateUserDTO dto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(dto.name());
        user.setPhoneNo(dto.phone());

        userRepository.save(user);

        return "User updated successfully";
    }

}
