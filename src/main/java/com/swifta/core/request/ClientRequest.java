package com.swifta.core.request;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClientRequest {

    @NotEmpty(message = "Firstname is Required")
    private String firstName;
    @NotEmpty(message = "Lastname is Required")
    private String lastName;
    @NotEmpty(message = "Phone is Required")
    private String phone;


}
