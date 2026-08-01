package com.drivefix.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import com.drivefix.dto.UserRegistrationDTO;
import com.drivefix.dto.UserResponseDTO;
import com.drivefix.entities.User;
import com.drivefix.enums.Role;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserMapper {
	
	private final ModelMapper modelMapper;
	
	
	public User toEntity(UserRegistrationDTO dto) {
		
		User user = modelMapper.map(dto,User.class);
		if(user.getRole()==null) {
			user.setRole(Role.ROLE_CUSTOMER);	
			
		}
		if(user.getActive()==null) {
			user.setActive(true);
		}
		return user;
		
	}
	
	public UserResponseDTO toUserResponseDTO(User user) {
		return modelMapper.map(user,UserResponseDTO.class);
		
	}

}
