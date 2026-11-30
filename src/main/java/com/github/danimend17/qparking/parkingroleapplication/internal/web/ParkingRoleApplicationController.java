package com.github.danimend17.qparking.parkingroleapplication.internal.web;

import com.github.danimend17.qparking.parkingroleapplication.internal.application.CreateParkingRoleApplicationService;
import com.github.danimend17.qparking.parkingroleapplication.internal.application.UserParkingRoleApplicationService;
import com.github.danimend17.qparking.shared.models.PageResult;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "parking-role-applications")
@RequiredArgsConstructor
public class ParkingRoleApplicationController {

    private final CreateParkingRoleApplicationService createRoleApplicationService;
    private final UserParkingRoleApplicationService userParkingRoleApplicationService;

    @PostMapping
    public ResponseEntity<ParkingRoleApplicationDto> createParkingRoleApplication(
            @Valid @RequestBody ParkingRoleApplicationRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createRoleApplicationService.createParkingRoleApplication(request));
    }

    @PatchMapping("approve/{id}")
    public ResponseEntity<?> approveRoleApplication(@PathVariable Long id) {
        userParkingRoleApplicationService.approveParkingRoleApplication(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("deny/{id}")
    public ResponseEntity<?> denyRoleApplication(@PathVariable Long id) {
        userParkingRoleApplicationService.denyParkingRoleApplication(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<PageResult<ParkingRoleApplicationDto>> getUserParkingRoleApplications(
            @RequestParam(required = false, defaultValue = "0") int pageNumber
    ) {
        return ResponseEntity.ok(userParkingRoleApplicationService
                .getParkingRoleApplications(pageNumber));
    }

}
