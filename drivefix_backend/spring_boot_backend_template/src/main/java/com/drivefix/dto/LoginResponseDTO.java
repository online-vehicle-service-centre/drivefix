package com.drivefix.dto;

import com.drivefix.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDTO {

    private String token;
    @Builder.Default
    private String tokenType = "Bearer";
    private UserResponseDTO user;
    private Role role;
}