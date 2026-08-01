package com.drivefix.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.drivefix.dto.AdminDashboardDTO;
import com.drivefix.dto.AdminShopDTO;
import com.drivefix.dto.UserResponseDTO;
import com.drivefix.service.AdminService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
	
	private final AdminService adminService;
	
	@GetMapping("/dashboard")
	public ResponseEntity<AdminDashboardDTO> getDashboardStats(){
		return ResponseEntity.ok(adminService.getDashboardStats());
		
	}
	
	@GetMapping("/users")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }
	
//	@DeleteMapping("/users/{id}")
//    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
//        adminService.deleteUser(id);
//        return ResponseEntity.ok("User deleted successfully");
//    }
	
	 @GetMapping("/shops")
	public ResponseEntity<List<AdminShopDTO>> getAllShops() {
	        return ResponseEntity.ok(adminService.getAllShops());
	}

	 @PatchMapping("/shops/{id}/approve")
	    public ResponseEntity<String> approveShop(@PathVariable Long id) {
	        adminService.approveShop(id);
	        return ResponseEntity.ok("Shop approved successfully");
	 }

}
