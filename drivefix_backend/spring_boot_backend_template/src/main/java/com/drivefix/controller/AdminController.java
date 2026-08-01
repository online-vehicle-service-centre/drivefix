package com.drivefix.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.drivefix.dto.AdminDashboardDTO;
import com.drivefix.dto.AdminServiceDTO;
import com.drivefix.dto.AdminShopDTO;
import com.drivefix.dto.ApiResponse;
import com.drivefix.dto.BookingResponseDTO;
import com.drivefix.dto.BookingStatusUpdateDTO;
import com.drivefix.dto.UserResponseDTO;
import com.drivefix.service.AdminService;

import jakarta.validation.Valid;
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
	 
	/* Desc - Retrieve all bookings available in the system
	 * URI - /api/admin/bookings
	 * Method - GET
	 * Input - None
	 * Successful Resp - SC 200 + ApiResponse<List<BookingResponseDTO>>
	 * Error Resp - SC 401 if user is not authenticated
	 * Error Resp - SC 403 if user is not authorized (non-admin)
	 */
	@GetMapping("/bookings")
    public ResponseEntity<ApiResponse<List<BookingResponseDTO>>> getAllBookings() {
        List<BookingResponseDTO> bookings = adminService.getAllBookings();
        return ResponseEntity.ok(ApiResponse.success("Bookings retrieved successfully", bookings));
    }

	/* Desc - Get complete details of a single booking by ID
	 * URI - /api/admin/bookings/{id}
	 * Method - GET
	 * Input - id : path var
	 * Successful Resp - SC 200 + ApiResponse<BookingResponseDTO>
	 * Error Resp - SC 400 if booking ID is invalid (<= 0)
	 * Error Resp - SC 404 if booking not found
	 */
	@GetMapping("/bookings/{id}")
    public ResponseEntity<ApiResponse<BookingResponseDTO>> getBookingById(@PathVariable Long id) {
        BookingResponseDTO booking = adminService.getBookingById(id);
        return ResponseEntity.ok(ApiResponse.success("Booking details retrieved successfully", booking));
    }

	/* Desc - Update the status of a specific booking
	 * URI - /api/admin/bookings/{id}/status
	 * Method - PUT
	 * Input - id : path var, dto : BookingStatusUpdateDTO (req body)
	 * Successful Resp - SC 200 + ApiResponse<BookingResponseDTO>
	 * Error Resp - SC 400 if validation fails or status is null/invalid
	 * Error Resp - SC 404 if booking not found
	 */
	@PutMapping("/bookings/{id}/status")
    public ResponseEntity<ApiResponse<BookingResponseDTO>> updateBookingStatus(
            @PathVariable Long id,
            @Valid @RequestBody BookingStatusUpdateDTO dto) {
        BookingResponseDTO updatedBooking = adminService.updateBookingStatus(id, dto.getStatus());
        return ResponseEntity.ok(ApiResponse.success("Booking status updated successfully", updatedBooking));
    }

	/* Desc - Delete a booking from the system
	 * URI - /api/admin/bookings/{id}
	 * Method - DELETE
	 * Input - id : path var
	 * Successful Resp - SC 200 + ApiResponse<String>
	 * Error Resp - SC 400 if booking ID is invalid (<= 0)
	 * Error Resp - SC 404 if booking not found
	 */
	@DeleteMapping("/bookings/{id}")
    public ResponseEntity<ApiResponse<String>> deleteBooking(@PathVariable Long id) {
        adminService.deleteBooking(id);
        return ResponseEntity.ok(ApiResponse.success("Booking deleted successfully"));
    }
}
