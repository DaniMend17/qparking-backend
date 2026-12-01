package com.github.danimend17.qparking.parkingaccess.internal.web;

import com.github.danimend17.qparking.parkingaccess.internal.ParkingAccessResponse;
import com.github.danimend17.qparking.parkingaccess.internal.PhoneNumberAccessRequest;
import com.github.danimend17.qparking.parkingaccess.internal.PhoneNumberAccessService;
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

    @PostMapping(path = "{id}")
    public ResponseEntity<ParkingAccessResponse> registerParkingAccess(
            @PathVariable Long id,
            @Valid @RequestBody PhoneNumberAccessRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(phoneNumberAccessService.registerParkingAccess(id, request));
    }

}
