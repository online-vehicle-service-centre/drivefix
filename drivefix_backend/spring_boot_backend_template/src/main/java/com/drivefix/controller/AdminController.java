package com.drivefix.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.drivefix.dto.AdminDashboardDTO;
import com.drivefix.dto.AdminServiceDTO;
import com.drivefix.dto.AdminShopDTO;
import com.drivefix.dto.ApiResponse;
import com.drivefix.dto.UserResponseDTO;
import com.drivefix.service.AdminService;

import org.springframework.web.bind.annotation.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
	
	private final AdminService adminService;
	
	/* Desc - Get overall dashboard statistics for administrator
	 * URI - /api/admin/dashboard
	 * Method - GET
	 * Input - None
	 * Successful Resp - SC 200 + AdminDashboardDTO
	 * Error Resp - SC 401 if authentication fails
	 * Error Resp - SC 403 if user does not have ADMIN role
	 */
	@GetMapping("/dashboard")
	public ResponseEntity<AdminDashboardDTO> getDashboardStats(){
		return ResponseEntity.ok(adminService.getDashboardStats());
		
	}
	
	/* Desc - Retrieve list of all registered users
	 * URI - /api/admin/users
	 * Method - GET
	 * Input - None
	 * Successful Resp - SC 200 + List<UserResponseDTO>
	 * Error Resp - SC 401 if authentication fails
	 * Error Resp - SC 403 if user does not have ADMIN role
	 */
	@GetMapping("/users")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }
	
//	@DeleteMapping("/users/{id}")
//    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
//        adminService.deleteUser(id);
//        return ResponseEntity.ok("User deleted successfully");
//    }
	
	/* Desc - Retrieve list of all service center repair shops
	 * URI - /api/admin/shops
	 * Method - GET
	 * Input - None
	 * Successful Resp - SC 200 + List<AdminShopDTO>
	 * Error Resp - SC 401 if authentication fails
	 * Error Resp - SC 403 if user does not have ADMIN role
	 */
	 @GetMapping("/shops")
	public ResponseEntity<List<AdminShopDTO>> getAllShops() {
	        return ResponseEntity.ok(adminService.getAllShops());
	}

	/* Desc - Approve a service center repair shop by ID
	 * URI - /api/admin/shops/{id}/approve
	 * Method - PATCH
	 * Input - id : path var
	 * Successful Resp - SC 200 + String
	 * Error Resp - SC 400 if shop ID is invalid
	 * Error Resp - SC 404 if shop is not found
	 */
	 @PatchMapping("/shops/{id}/approve")
	    public ResponseEntity<String> approveShop(@PathVariable Long id) {
	        adminService.approveShop(id);
	        return ResponseEntity.ok("Shop approved successfully");
	 }
	 
	/* Desc - Retrieve list of all available services
	 * URI - /api/admin/services
	 * Method - GET
	 * Input - None
	 * Successful Resp - SC 200 + List<AdminServiceDTO>
	 * Error Resp - SC 401 if authentication fails
	 * Error Resp - SC 403 if user does not have ADMIN role
	 */
	 @GetMapping("/services")
	    public ResponseEntity<List<AdminServiceDTO>> getAllServices() {
	        return ResponseEntity.ok(adminService.getAllServices());
	 }
	 
	/* Desc - Create a new vehicle service
	 * URI - /api/admin/services
	 * Method - POST
	 * Input - dto : AdminServiceDTO (req body)
	 * Successful Resp - SC 201 + AdminServiceDTO
	 * Error Resp - SC 400 if validation fails or request data is invalid
	 * Error Resp - SC 404 if service center is not found
	 */
	 @PostMapping("/services")
	    public ResponseEntity<AdminServiceDTO> createService(@RequestBody AdminServiceDTO dto) {
	        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.createService(dto));
	  }
	 
	 
	 /* Desc - Delete an existing service from the system
	  * URI - /api/admin/services/{id}
	  * Method - DELETE
	  * Input - id : path var
	  * Successful Resp - SC 200 + ApiResponse<String>
	  * Error Resp - SC 400 if service ID is invalid (<= 0)
	  * Error Resp - SC 404 if service not found
	  * Error Resp - SC 409 if service is referenced by existing job cards
	  */

	 @DeleteMapping("/services/{id}")
	    public ResponseEntity<ApiResponse<String>> deleteService(@PathVariable Long id) {
	        adminService.deleteService(id);
	        return ResponseEntity.ok(ApiResponse.success("Service deleted successfully"));
	 }
	 
}
