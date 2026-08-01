package com.drivefix.service;

import com.drivefix.dto.BookingRequestDTO;
import com.drivefix.dto.BookingResponseDTO;

public interface BookingService {
	BookingResponseDTO createBooking(Long userId, BookingRequestDTO dto);
}
