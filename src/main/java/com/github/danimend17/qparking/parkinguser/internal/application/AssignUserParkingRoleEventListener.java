package com.github.danimend17.qparking.parkinguser.internal.application;

import com.github.danimend17.qparking.parkingroleapplication.ParkingRoleApplicationApprovedEvent;
import com.github.danimend17.qparking.parkinguser.UserParkingRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssignUserParkingRoleEventListener {

    private final UserParkingRoleService userParkingRoleService;

    @EventListener
    public void onParkingRoleApplicationApproved(ParkingRoleApplicationApprovedEvent event) {
        userParkingRoleService.assignUserParkingRole(
                event.userId(),
                event.parkingId(),
                event.parkingRoleId()
        );
    }
}
