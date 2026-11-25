package com.github.danimend17.qparking.parkingrole.internal.request;

import com.github.danimend17.qparking.shared.models.PageResult;

public interface ParkingRoleApplicationService {
    ParkingRoleApplicationDto createParkingRoleApplication(ParkingRoleApplicationRequest applicationRequest);

    void approveParkingRoleApplication(Long applicationId);

    PageResult<ParkingRoleApplicationDto> getParkingRoleApplications();

}
