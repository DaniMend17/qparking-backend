package com.github.danimend17.qparking.parkingroleapplication.request;

import com.github.danimend17.qparking.shared.models.PageResult;

public interface UserParkingRoleApplicationService {
    void approveParkingRoleApplication(Long applicationId);

    void denyParkingRoleApplication(Long applicationId);

    PageResult<ParkingRoleApplicationDto> getParkingRoleApplications(int pageNumber);
}
