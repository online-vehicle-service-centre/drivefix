package com.drivefix.dto;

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
public class AdminServiceDTO {
    private Long id;
    private String serviceName;
    private String category;
    private Double price;
    private Boolean active;
    private Long serviceCenterId;
    private String serviceCenterName;
}


