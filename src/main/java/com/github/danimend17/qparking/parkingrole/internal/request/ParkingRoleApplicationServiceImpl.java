package com.github.danimend17.qparking.parkingrole.internal.request;

import com.github.danimend17.qparking.shared.models.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ParkingRoleApplicationServiceImpl implements ParkingRoleApplicationService {

    private final ParkingRoleApplicationRepository parkingRoleApplicationRepository;

    @Override
    public ParkingRoleApplicationDto createParkingRoleApplication(ParkingRoleApplicationRequest applicationRequest) {
        return null;
    }

    @Override
    public void approveParkingRoleApplication() {

    }

    @Override
    public PageResult<ParkingRoleApplicationDto> getParkingRoleApplications() {
        return null;
    }
}
