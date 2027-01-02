package com.doctor.Controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doctor.DTO.UpdateUserDTO;
import com.doctor.DTO.addDTO;
import com.doctor.DTO.errorDTO;
import com.doctor.Entities.User;
import com.doctor.Service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor

public class UserController {
	private final UserService userService;
	
	@GetMapping("/{name}")
	public ResponseEntity<?> findByName(@PathVariable String name) {
	    try {
	        return ResponseEntity.ok(userService.findByName(name));
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(new errorDTO(e.getMessage(), LocalDateTime.now()));
	    }
	}

	@GetMapping
	public ResponseEntity<?> findAll() {
	    try {
	        return ResponseEntity.ok(userService.findAll());
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(new errorDTO(e.getMessage(), LocalDateTime.now()));
	    }
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<?> findById(@PathVariable Long id){
		try {
			return ResponseEntity.ok(userService.findById(id));
		} catch(Exception e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new errorDTO(e.getMessage(), LocalDateTime.now()));
		}
	}
	
	
	
	
	
	@DeleteMapping("/id/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Long id) {
	    try {
	        userService.deleteById(id);

	        return ResponseEntity.ok("User deleted successfully!");

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(new errorDTO(e.getMessage(), LocalDateTime.now()));
	    }
	}
	
	
	
	
	@PostMapping
	public ResponseEntity<?> addUser(@RequestBody addDTO dto) {
	    try {
	        User savedUser = userService.addUser(dto);
	        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);

	    } catch (Exception e) {
	        e.printStackTrace();

	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                .body(new errorDTO(e.getMessage(), LocalDateTime.now()));
	    }
	}
	
	
	
	@PutMapping("/{userId}")
    public ResponseEntity<?> updateUser(
            @PathVariable Long userId,
            @Valid @RequestBody UpdateUserDTO dto) {

        return ResponseEntity.ok(userService.updateUser(userId, dto));
    }
}
