package com.drivefix.service;

import com.drivefix.dto.ChangePasswordDTO;
import com.drivefix.dto.LoginDTO;
import com.drivefix.dto.LoginResponseDTO;
import com.drivefix.dto.ProfileUpdateDTO;
import com.drivefix.dto.UserRegistrationDTO;
import com.drivefix.dto.UserResponseDTO;

import jakarta.validation.Valid;

public interface UserService {

	UserResponseDTO registerUser(UserRegistrationDTO dto);

	UserResponseDTO getUserProfile(Long id);

	UserResponseDTO updateUserProfile(Long id,ProfileUpdateDTO dto);
	
	void changePassword(Long id,ChangePasswordDTO dto);

	LoginResponseDTO loginUser(LoginDTO dto);
	
}
