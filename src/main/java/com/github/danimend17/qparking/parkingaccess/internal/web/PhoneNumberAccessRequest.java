package com.github.danimend17.qparking.parkingaccess.internal.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PhoneNumberAccessRequest(
        @NotBlank(message = "Phone number is mandatory")
        @Size(min = 10, max = 10, message = "Phone number length must be 10 numbers")
        @Pattern(regexp = "^[0-9]{10}$", message = "Invalid phone number format")
        String phoneNumber
) {
}
