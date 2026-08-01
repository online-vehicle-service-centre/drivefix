package com.drivefix.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.drivefix.dto.ApiResponse;
import com.drivefix.dto.ChangePasswordDTO;
import com.drivefix.dto.ProfileUpdateDTO;
import com.drivefix.dto.UserRegistrationDTO;
import com.drivefix.dto.UserResponseDTO;
import com.drivefix.service.UserService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
//@CrossOrigin(origins="*")

public class UserController {
	
	private final  UserService userService;
	
	
	
	// USER Registration 
	@PostMapping({"/users/register"})
	public ResponseEntity<ApiResponse<UserResponseDTO>> registerUser(@Valid @RequestBody UserRegistrationDTO dto){
		UserResponseDTO registeredUser = userService.registerUser(dto);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.success("User register successfuly",registeredUser));
		
		
	}
	
	
	//Get user profile 
	@GetMapping({"/users/profile/{id}", "/customer/profile/{id}"})
    public ResponseEntity<ApiResponse<UserResponseDTO>> getUserProfileById(@PathVariable Long id) {
    
        UserResponseDTO profile = userService.getUserProfile(id);
        
        return ResponseEntity.ok(ApiResponse.success("Profile fetched successfully", profile));
    }
	
	
	
	//update user profile
	@PutMapping({"/users/profile/{id}", "/customer/profile/{id}"})
    public ResponseEntity<ApiResponse<UserResponseDTO>> updateUserProfileById(
            @PathVariable Long id,
            @Valid @RequestBody ProfileUpdateDTO dto) {
        UserResponseDTO updatedProfile = userService.updateUserProfile(id, dto);
        return ResponseEntity.ok(ApiResponse.success("Profile updated successfully", updatedProfile));
    }
	
	
	
	//password change 
	
	@PostMapping({"/users/change-password/{id}", "/customer/change-password/{id}"})
    public ResponseEntity<ApiResponse<String>> changePassword(
            @PathVariable Long id,
            @Valid @RequestBody ChangePasswordDTO dto) {
        userService.changePassword(id, dto);
        return ResponseEntity.ok(ApiResponse.success("Password updated successfully"));
    }
	

}
