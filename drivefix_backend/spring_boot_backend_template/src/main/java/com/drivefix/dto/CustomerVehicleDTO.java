package com.drivefix.dto;

import com.drivefix.enums.FuelType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerVehicleDTO {
    private Long id;
    private String vehicleNumber;
    private String brand;
    private String model;
    private FuelType fuelType;
    private Integer manufactureYear;
    private String color;
}
