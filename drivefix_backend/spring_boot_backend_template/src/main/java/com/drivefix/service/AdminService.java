package com.drivefix.service;

import java.util.List;

import com.drivefix.dto.AdminDashboardDTO;
import com.drivefix.dto.AdminServiceDTO;
import com.drivefix.dto.AdminShopDTO;
import com.drivefix.dto.BookingResponseDTO;
import com.drivefix.dto.UserResponseDTO;
import com.drivefix.enums.BookingStatus;

public interface AdminService {

	AdminDashboardDTO getDashboardStats();

	List<UserResponseDTO> getAllUsers();

	void deleteUser(Long id);

	List<AdminShopDTO> getAllShops();

	void approveShop(Long id);

	List<AdminServiceDTO> getAllServices();
	AdminServiceDTO createService(AdminServiceDTO dto);

	void deleteService(Long id);

	List<BookingResponseDTO> getAllBookings();

	BookingResponseDTO getBookingById(Long id);

	BookingResponseDTO updateBookingStatus(Long id, BookingStatus status);

	void deleteBooking(Long id);
}
