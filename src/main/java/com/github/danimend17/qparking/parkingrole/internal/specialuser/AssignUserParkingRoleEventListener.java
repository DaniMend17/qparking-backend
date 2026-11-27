package com.github.danimend17.qparking.parkingrole.internal.specialuser;

import com.github.danimend17.qparking.parkingroleapplication.request.ParkingRoleApplicationApprovedEvent;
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
