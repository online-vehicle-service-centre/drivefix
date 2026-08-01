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
import com.drivefix.dto.LoginDTO;
import com.drivefix.dto.LoginResponseDTO;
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
@CrossOrigin(origins="*")

public class UserController {
	
	private final  UserService userService;
	
	
	
	/* Desc - Register a new user in the system
	 * URI - /api/users/register
	 * Method - POST
	 * Input - dto : UserRegistrationDTO (req body)
	 * Successful Resp - SC 201 + ApiResponse<UserResponseDTO>
	 * Error Resp - SC 400 if validation fails or input data is invalid
	 * Error Resp - SC 409 if email or phone number is already registered
	 */
	@PostMapping({"/users/register"})
	public ResponseEntity<ApiResponse<UserResponseDTO>> registerUser(@Valid @RequestBody UserRegistrationDTO dto){
		UserResponseDTO registeredUser = userService.registerUser(dto);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.success("User register successfuly",registeredUser));
			
	}
	
	
	/* Desc - Authenticate user using email and password
	 * URI - /api/users/login
	 * Method - POST
	 * Input - LoginDTO (Request Body)
	 * Successful Resp - SC 200 + ApiResponse<LoginResponseDTO>
	 * Error Resp - SC 400 if request body validation fails
	 * Error Resp - SC 401 if email or password is invalid
	 * Error Resp - SC 403 if user account is inactive or disabled
	 */
	@PostMapping("/users/login")
	public ResponseEntity<ApiResponse<LoginResponseDTO>> loginUser(
	        @Valid @RequestBody LoginDTO dto) {

	    LoginResponseDTO loginResponse = userService.loginUser(dto);
	    return ResponseEntity.ok(ApiResponse.success("Login successful", loginResponse));
	}
	
	
	
	/* Desc - Get user profile details by user ID
	 * URI - /api/users/profile/{id}, /api/customer/profile/{id}
	 * Method - GET
	 * Input - id : path var
	 * Successful Resp - SC 200 + ApiResponse<UserResponseDTO>
	 * Error Resp - SC 400 if user ID is invalid
	 * Error Resp - SC 404 if user profile is not found
	 */
	@GetMapping({"/users/profile/{id}", "/customer/profile/{id}"})
    public ResponseEntity<ApiResponse<UserResponseDTO>> getUserProfileById(@PathVariable Long id) {
    
        UserResponseDTO profile = userService.getUserProfile(id);
        
        return ResponseEntity.ok(ApiResponse.success("Profile fetched successfully", profile));
    }
	
	/* Desc - Update user profile information by user ID
	 * URI - /api/users/profile/{id}, /api/customer/profile/{id}
	 * Method - PUT
	 * Input - id : path var, dto : ProfileUpdateDTO (req body)
	 * Successful Resp - SC 200 + ApiResponse<UserResponseDTO>
	 * Error Resp - SC 400 if validation fails or input data is invalid
	 * Error Resp - SC 404 if user profile is not found
	 */
	@PutMapping({"/users/profile/{id}", "/customer/profile/{id}"})
    public ResponseEntity<ApiResponse<UserResponseDTO>> updateUserProfileById(
            @PathVariable Long id,
            @Valid @RequestBody ProfileUpdateDTO dto) {
        UserResponseDTO updatedProfile = userService.updateUserProfile(id, dto);
        return ResponseEntity.ok(ApiResponse.success("Profile updated successfully", updatedProfile));
    }
	
	/* Desc - Change password for a specific user
	 * URI - /api/users/change-password/{id}, /api/customer/change-password/{id}
	 * Method - POST
	 * Input - id : path var, dto : ChangePasswordDTO (req body)
	 * Successful Resp - SC 200 + ApiResponse<String>
	 * Error Resp - SC 400 if validation fails or current password is incorrect
	 * Error Resp - SC 404 if user is not found
	 */
	@PostMapping({"/users/change-password/{id}", "/customer/change-password/{id}"})
    public ResponseEntity<ApiResponse<String>> changePassword(
            @PathVariable Long id,
            @Valid @RequestBody ChangePasswordDTO dto) {
        userService.changePassword(id, dto);
        return ResponseEntity.ok(ApiResponse.success("Password updated successfully"));
    }
	

}
