package com.github.danimend17.qparking.parkingroleapplication.internal.web;

import com.github.danimend17.qparking.parkingrole.ParkingRoleDto;
import com.github.danimend17.qparking.parkingroleapplication.internal.domain.ParkingRoleApplication;
import com.github.danimend17.qparking.user.UserDto;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ParkingRoleApplicationMapper {
    public static ParkingRoleApplicationDto toDto(
            ParkingRoleApplication application,
            UserDto user,
            ParkingRoleDto parkingRole
    ) {
        return new ParkingRoleApplicationDto(
                application.getApplicationId(),
                user.firstName() + " " + user.lastName(),
                user.phoneNumber(),
                parkingRole.roleName(),
                application.getApplicationStatus()
        );
    }
}
