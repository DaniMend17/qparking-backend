package com.github.danimend17.qparking.qrcode;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.UUID;

public record QrCodeRequest(
        @NotBlank(message = "UUID code value is mandatory")
        @UUID(message = "UUID code value does not have a valid UUID format")
        String uuidCode
) {
}
