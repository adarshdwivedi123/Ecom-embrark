package com_app.ecom.dto;


import com_app.ecom.model.Address;
import com_app.ecom.model.UserRole;
import lombok.Data;

@Data
public class UserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Address address;

}
