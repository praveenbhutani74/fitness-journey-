package com.fitness.user.Service;

import org.springframework.stereotype.Service;

import com.fitness.user.Dto.RegisterRequest;
import com.fitness.user.Dto.UserResponse;
import com.fitness.user.Entity.EUser;
import com.fitness.user.Repository.UserRepository;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Service
@Slf4j
@AllArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;

	public UserResponse register(RegisterRequest request) {
		
		if(userRepository.existsByEmail(request.getEmail())){
			throw new RuntimeException("Email Already Exists");
		}
		
		EUser eUser = new EUser();
		eUser.setEmail(request.getEmail());
		eUser.setFirstName(request.getFirstName());
		eUser.setLastName(request.getLastName());
		eUser.setPassword(request.getPassword());
		 EUser savedUser = userRepository.save(eUser);
	        UserResponse userResponse = new UserResponse();
	        userResponse.setId(savedUser.getId());
	        userResponse.setPassword(savedUser.getPassword());
//	        userResponse.setKeycloakId(savedUser.getKeycloakId());
	        userResponse.setEmail(savedUser.getEmail());
	        userResponse.setFirstName(savedUser.getFirstName());
	        userResponse.setLastName(savedUser.getLastName());
	        userResponse.setCreatedAt(savedUser.getCreatedAt());
	        userResponse.setUpdatedAt(savedUser.getUpdatedAt());
	        return userResponse;
		
		
	}
	
	 public UserResponse getUserProfile(String userId) {
	        EUser user = userRepository.findById(userId)
	                .orElseThrow(() -> new RuntimeException("User not found"));
	        UserResponse userResponse = new UserResponse();
	        userResponse.setId(user.getId());
	        userResponse.setPassword(user.getPassword());
	        userResponse.setEmail(user.getEmail());
	        userResponse.setFirstName(user.getFirstName());
	        userResponse.setLastName(user.getLastName());
	        userResponse.setCreatedAt(user.getCreatedAt());
	        userResponse.setUpdatedAt(user.getUpdatedAt());
	        return userResponse;

	    }

	
}
