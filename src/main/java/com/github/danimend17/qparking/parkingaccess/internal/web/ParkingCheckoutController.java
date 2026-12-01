package com.github.danimend17.qparking.parkingaccess.internal.web;

import com.github.danimend17.qparking.parkingaccess.internal.ParkingCheckoutService;
import com.github.danimend17.qparking.parkingaccess.internal.ParkingCheckoutSummaryDto;
import com.github.danimend17.qparking.parkingaccess.internal.PhoneNumberAccessRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "parking-checkout")
@RequiredArgsConstructor
public class ParkingCheckoutController {

    private final ParkingCheckoutService parkingCheckoutService;

    @PostMapping(path = "{id}")
    public ResponseEntity<ParkingCheckoutSummaryDto> checkout(
            @PathVariable Long id,
            @Valid @RequestBody PhoneNumberAccessRequest request
    ) {
        return ResponseEntity.ok(parkingCheckoutService.checkout(id, request));
    }

}
