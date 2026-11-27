package com.github.danimend17.qparking.parkingroleapplication.internal.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ParkingRoleApplicationRequest(
        @NotBlank(message = "Parking name is mandatory")
        @Size(min = 10, max = 120,
                message = "Parking name must have a min length of 10 characters and a max length of 120 characters")
        String parkingName,

        @NotBlank(message = "Phone number is mandatory")
        @Size(min = 10, max = 10, message = "Phone number length must be 10 numbers")
        @Pattern(regexp = "^[0-9]*$", message = "Invalid phone number format")
        String phoneNumber,

        @NotBlank(message = "Role name value is mandatory")
        @Pattern(regexp = "^[a-zA-Z0-9 ]*$", message = "Role name contains invalid characters")
        @Size(min = 4, max = 50, message = "Role name length must be between 4 and 50 characters")
        String roleName
) {
}
