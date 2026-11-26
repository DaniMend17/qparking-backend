package com.github.danimend17.qparking.parkingrole.internal.specialuser;

import com.github.danimend17.qparking.parkingrole.internal.request.AssignUserParkingRoleEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssignUserParkingRoleEventListener {

    private final ParkingUserRepository parkingUserRepository;

    @EventListener

    public void onUserParkingRoleAssigned(AssignUserParkingRoleEvent event) {

    }
}
