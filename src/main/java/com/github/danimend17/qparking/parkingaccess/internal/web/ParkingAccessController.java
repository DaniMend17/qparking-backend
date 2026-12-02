package com.github.danimend17.qparking.parkingaccess.internal.web;

import com.github.danimend17.qparking.parkingaccess.internal.*;
import com.github.danimend17.qparking.parkingaccess.internal.application.ParkingCheckoutService;
import com.github.danimend17.qparking.parkingaccess.internal.application.PhoneNumberAccessService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "parking-access")
@RequiredArgsConstructor
public class ParkingAccessController {

    private final PhoneNumberAccessService phoneNumberAccessService;
    private final ParkingCheckoutService parkingCheckoutService;

    @PostMapping(path = "entries/{readerId}")
    public ResponseEntity<ParkingAccessResponse> registerParkingAccess(
            @PathVariable Long readerId,
            @Valid @RequestBody PhoneNumberAccessRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(phoneNumberAccessService.registerParkingAccess(readerId, request));
    }

    @PostMapping(path = "checkouts/{readerId}")
    public ResponseEntity<ParkingCheckoutResponse> checkout(
            @PathVariable Long readerId,
            @Valid @RequestBody PhoneNumberAccessRequest request
    ) {
        return ResponseEntity.ok(parkingCheckoutService.checkout(readerId, request));
    }

}
