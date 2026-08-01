package com.drivefix.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.drivefix.dto.ApiResponse;
import com.drivefix.dto.BookingRequestDTO;
import com.drivefix.dto.BookingResponseDTO;
import com.drivefix.service.BookingService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Validated
@CrossOrigin(origins = "*")
public class BookingController {
	 private final BookingService bookingService;

	 /* Desc - Create a new service booking (JobCard) for a customer
	 * URI - /api/users/{userId}/bookings
	 * Method - POST
	 * Input - userId : path var, bookingRequestDTO : req body
	 * Successful Resp - SC 201 + ApiResponse<BookingResponseDTO>
	 * Error Resp - SC 400 if validation fails, past date, or vehicle does not belong to customer
	 * Error Resp - SC 404 if customer, vehicle, service, or service center is not found
	 */
	 @PostMapping("/users/{userId}/bookings")
	 public ResponseEntity<ApiResponse<BookingResponseDTO>> createBooking(
			 @PathVariable @Min(value = 1, message = "User ID must be a positive integer") Long userId,
	         @Valid @RequestBody BookingRequestDTO bookingRequestDTO) {

		 		BookingResponseDTO response =
	                bookingService.createBooking(userId, bookingRequestDTO);

		 		return ResponseEntity.status(HttpStatus.CREATED)
	                .body(ApiResponse.success(
	                        "Service booking created successfully",
	                        response));
	    }
	 
	 /* Desc - Get all bookings of a specific customer
	     * URI - /api/users/{userId}/bookings
	     * Method - GET
	     * Input - userId : path var
	     * Successful Resp - SC 200 + ApiResponse<List<BookingResponseDTO>>
	     * Error Resp - SC 400 if userId is invalid (<= 0)
	     * Error Resp - SC 404 if customer not found or user is not a customer
	     */
	    @GetMapping("/users/{userId}/bookings")
	    public ResponseEntity<ApiResponse<List<BookingResponseDTO>>> getBookingsByUserId(
	            @PathVariable @Min(value = 1, message = "User ID must be a positive integer") Long userId) {

	        List<BookingResponseDTO> bookings =
	                bookingService.getBookingsByUserId(userId);

	        return ResponseEntity.ok(
	                ApiResponse.success(
	                        "Bookings retrieved successfully",
	                        bookings));
	    }
	    
	    /* Desc - Get complete details of a single booking (JobCard)
	     * URI - /api/bookings/{bookingId}
	     * Method - GET
	     * Input - bookingId : path var
	     * Successful Resp - SC 200 + ApiResponse<BookingResponseDTO>
	     * Error Resp - SC 400 if bookingId is invalid (<= 0)
	     * Error Resp - SC 404 if booking not found
	     */
	    @GetMapping("/bookings/{bookingId}")
	    public ResponseEntity<ApiResponse<BookingResponseDTO>> getBookingById(
	            @PathVariable @Min(value = 1, message = "Booking ID must be a positive integer") Long bookingId) {

	        BookingResponseDTO booking =
	                bookingService.getBookingById(bookingId);

	        return ResponseEntity.ok(
	                ApiResponse.success(
	                        "Booking details retrieved successfully",
	                        booking));
	    }
	    
	    /* Desc - Cancel an existing service booking
	     * URI - /api/bookings/{bookingId}/cancel
	     * Method - PUT
	     * Input - bookingId : path var
	     * Successful Resp - SC 200 + ApiResponse<String>
	     * Error Resp - SC 400 if booking is already cancelled, rejected, in-progress, or completed
	     * Error Resp - SC 404 if booking not found
	     */
	    @PutMapping("/bookings/{bookingId}/cancel")
	    public ResponseEntity<ApiResponse<String>> cancelBooking(
	            @PathVariable @Min(value = 1, message = "Booking ID must be a positive integer") Long bookingId) {

	        bookingService.cancelBooking(bookingId);

	        return ResponseEntity.ok(
	                ApiResponse.success(
	                        "Booking cancelled successfully"));
	    }
}
