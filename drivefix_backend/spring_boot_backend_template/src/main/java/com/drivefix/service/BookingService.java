package com.drivefix.service;

import java.util.List;

import com.drivefix.dto.BookingRequestDTO;
import com.drivefix.dto.BookingResponseDTO;

public interface BookingService {
	BookingResponseDTO createBooking(Long userId, BookingRequestDTO dto);
	
	List<BookingResponseDTO> getBookingsByUserId(Long userId);
	
	BookingResponseDTO getBookingById(Long bookingId);
	
	void cancelBooking(Long bookingId);
}
