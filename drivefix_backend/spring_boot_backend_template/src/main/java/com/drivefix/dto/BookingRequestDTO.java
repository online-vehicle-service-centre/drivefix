package com.drivefix.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingRequestDTO {

    @NotNull(message = "Vehicle ID is required")
    private Long vehicleId;

    @NotNull(message = "Service ID is required")
    private Long serviceId;

    @NotNull(message = "Repair shop ID is required")
    private Long serviceCenterId;

    @NotNull(message = "Schedule date is required")
    private LocalDate scheduleDate;

    private String scheduleTime;
    private String problemDescription;
}

