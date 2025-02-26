package com.swifta.core.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerResponseDto {
    private long Id;
    private String phone;
    private String dateOfBirth;
    private String userId;

}
