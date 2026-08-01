package com.drivefix.service;

import org.springframework.stereotype.Service;

import com.drivefix.dto.ChangePasswordDTO;
import com.drivefix.dto.LoginDTO;
import com.drivefix.dto.LoginResponseDTO;
import com.drivefix.dto.ProfileUpdateDTO;
import com.drivefix.dto.UserRegistrationDTO;
import com.drivefix.dto.UserResponseDTO;
import com.drivefix.entities.User;
import com.drivefix.enums.Role;
import com.drivefix.exception.ResourceNotFoundException;
import com.drivefix.exception.UserAlreadyExistsException;
import com.drivefix.mapper.UserMapper;
import com.drivefix.repository.UserRepository;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor

public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;
	private final UserMapper userMapper;
	

	@Override
	public UserResponseDTO registerUser(UserRegistrationDTO dto) {
		
		if (userRepository.existsByEmail(dto.getEmail())) {
			throw new UserAlreadyExistsException("Email is already registerd: "+ dto.getEmail());
			
		}
		
		if (userRepository.existsByPhone(dto.getPhone())) {
			throw new UserAlreadyExistsException("phone number is already exists");
		}
		
		User user = userMapper.toEntity(dto);
		user.setPassword(dto.getPassword());
		user.setRole(Role.ROLE_CUSTOMER);
		user.setActive(true);
		
		User savedUser = userRepository.save(user);
		return userMapper.toUserResponseDTO(savedUser);
		
	}
	@Override
	public LoginResponseDTO loginUser(LoginDTO dto) {
	    throw new UnsupportedOperationException("Login implementation is pending.");
	}
	
	
	
	
	
	
	@Override
    @Transactional(readOnly = true)
    public UserResponseDTO getUserProfile(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return userMapper.toUserResponseDTO(user);
    }
	
	@Override
    public UserResponseDTO updateUserProfile(Long id, ProfileUpdateDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        if (dto.getFirstName() != null) user.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) user.setLastName(dto.getLastName());
        if (dto.getPhone() != null) user.setPhone(dto.getPhone());
        if (dto.getAddress() != null) user.setAddress(dto.getAddress());
        if (dto.getCity() != null) user.setCity(dto.getCity());
        if (dto.getState() != null) user.setState(dto.getState());
        if (dto.getPincode() != null) user.setPincode(dto.getPincode());

        User updatedUser = userRepository.save(user);
        return userMapper.toUserResponseDTO(updatedUser);
    }





	@Override
	public void changePassword(Long id, ChangePasswordDTO dto) {
		// TODO Auto-generated method stub
		
	}
	
	
	

}
