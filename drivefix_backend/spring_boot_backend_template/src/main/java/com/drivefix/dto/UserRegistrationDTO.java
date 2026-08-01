package com.drivefix.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRegistrationDTO {
	
	
	
	 @NotBlank(message = "First name is required")
	    @Size(max = 50, message = "First name cannot more than  50 characters")
	    private String firstName;

	    @NotBlank(message = "Last name is required")
	    @Size(max = 50, message = "Last name cannot more than 50 characters")
	    private String lastName;

	    @NotBlank(message = "Email is required")
	    @Email(message = "Invalid email format")
	    private String email;

	    @NotBlank(message = "Phone number is required")
	    @Size(min = 10, max = 10, message = "Phone number must be 10 digits")
	    private String phone;

	    @NotBlank(message = "Password is required")
	    @Size(min = 6, message = "Password must be at least 6 characters")
	    private String password;

	    private String address;
	    private String city;
	    private String state;
	    private String pincode;
}
