package com.github.danimend17.qparking.parkingroleapplication.internal.application;

import com.github.danimend17.qparking.parkingroleapplication.internal.web.ParkingRoleApplicationDto;
import com.github.danimend17.qparking.parkingroleapplication.internal.web.ParkingRoleApplicationRequest;

public interface CreateParkingRoleApplicationService {

    ParkingRoleApplicationDto createParkingRoleApplication(ParkingRoleApplicationRequest applicationRequest);

}
