package com.github.danimend17.qparking.parkingrole.internal.application;

import com.github.danimend17.qparking.parkingrole.ParkingRoleApplicationDto;
import com.github.danimend17.qparking.parkingrole.internal.web.ParkingRoleApplicationRequest;
import com.github.danimend17.qparking.shared.models.PageResult;

public interface ParkingRoleApplicationService {
    ParkingRoleApplicationDto createParkingRoleApplication(ParkingRoleApplicationRequest applicationRequest);

    void approveParkingRoleApplication();

    PageResult<ParkingRoleApplicationDto> getParkingRoleApplications();

}
