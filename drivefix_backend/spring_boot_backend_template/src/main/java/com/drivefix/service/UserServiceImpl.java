package com.drivefix.service;

import com.drivefix.dto.ChangePasswordDTO;
import com.drivefix.dto.LoginDTO;
import com.drivefix.dto.LoginResponseDTO;
import com.drivefix.dto.ProfileUpdateDTO;
import com.drivefix.dto.UserRegistrationDTO;
import com.drivefix.dto.UserResponseDTO;
import com.drivefix.entities.User;
import com.drivefix.enums.Role;
import com.drivefix.exception.InvalidCredentialsException;
import com.drivefix.exception.ResourceNotFoundException;
import com.drivefix.exception.UserAlreadyExistsException;
import com.drivefix.mapper.UserMapper;
import com.drivefix.repository.UserRepository;
import com.drivefix.security.CustomUserDetailsImpl;
import com.drivefix.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @Override
    public UserResponseDTO registerUser(UserRegistrationDTO dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new UserAlreadyExistsException("Email is already registered: " + dto.getEmail());
        }

        if (userRepository.existsByPhone(dto.getPhone())) {
            throw new UserAlreadyExistsException("Phone number is already registered: " + dto.getPhone());
        }

        User user = userMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.ROLE_CUSTOMER);
        user.setActive(true);

        User savedUser = userRepository.save(user);
        return userMapper.toUserResponseDTO(savedUser);
    }

    @Override
    public LoginResponseDTO loginUser(LoginDTO dto) {
        // Authenticate using AuthenticationManager
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword());
        Authentication fullyAuthenticated = authenticationManager.authenticate(authentication);
        
        CustomUserDetailsImpl userDetails = (CustomUserDetailsImpl) fullyAuthenticated.getPrincipal();
        
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found after successful authentication"));
                
        if (!Boolean.TRUE.equals(user.getActive())) {
            throw new InvalidCredentialsException("User account is inactive. Please contact support.");
        }

        String token = jwtUtils.generateJwt(userDetails);
        UserResponseDTO userDTO = userMapper.toUserResponseDTO(user);

        return LoginResponseDTO.builder()
                .token(token)
                .tokenType("Bearer")
                .user(userDTO)
                .role(user.getRole())
                .build();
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
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        if (!passwordEncoder.matches(dto.getCurrentPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Current password does not match");
        }

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);
    }
}
