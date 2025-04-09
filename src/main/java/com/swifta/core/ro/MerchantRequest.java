package com.swifta.core.ro;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MerchantRequest {

    @NotEmpty(message = "merchant Id is Required")
    private String merchantId;
    @NotEmpty(message = "Name is Required")
    private String name;
    @NotEmpty(message = "Email is Required")
    private String email;
    private String role; //TODO: This from the form is not clear
    @NotEmpty(message = "Phone is Required")
    private String phone;
    private boolean active;
    private String type; //TODO: This from the form is not clear

}
