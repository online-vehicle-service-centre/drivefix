package com.drivefix.dto;

import com.drivefix.enums.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponseDTO {

    private Long id;
    private LocalDate scheduleDate;
    private String scheduleTime;
    private BookingStatus status;
    private Double totalAmount;
    private String problemDescription;
    private LocalDateTime createdAt;

    // References
    private Long customerId;
    private String customerName;

    private Long vehicleId;
    private String vehicleNumber;
    private String vehicleName;

    private Long serviceId;
    private String serviceName;

    private Long serviceCenterId;
    private String shopName;
}

