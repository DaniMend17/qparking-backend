package com.github.danimend17.qparking.parkingrole.internal.request;

import com.github.danimend17.qparking.parking.UserParkingService;
import com.github.danimend17.qparking.parkingrole.internal.specialuser.UserParkingRoleService;
import com.github.danimend17.qparking.shared.models.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class UserParkingRoleApplicationServiceImpl implements UserParkingRoleApplicationService {

    private final ParkingRoleApplicationRepository parkingRoleApplicationRepository;
    private final UserParkingService userParkingService;
    private final UserParkingRoleService userParkingRoleService;
    private static final int PAGE_SIZE = 10;

    @Override
    public void approveParkingRoleApplication(Long applicationId) {
        final Long userParkingId = userParkingService.getUserParkingId();
        final ParkingRoleApplication roleApplication = parkingRoleApplicationRepository
                .findByApplicationIdAndParkingId(applicationId, userParkingId)
                .orElseThrow(ParkingRoleApplicationNotFoundException::new);

        if (userParkingRoleService.hasAParkingRole(roleApplication.getUserId(), userParkingId)) {
            throw new InvalidParkingRoleAssignmentException();
        }
        roleApplication.approveRoleApplication();
    }

    @Override
    public void denyParkingRoleApplication(Long applicationId) {

    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<ParkingRoleApplicationDto> getParkingRoleApplications(int pageNumber) {
        parkingRoleApplicationRepository
                .findAllByParkingId(
                        userParkingService.getUserParkingId(),
                        PageRequest.of(pageNumber, PAGE_SIZE, Sort.by("createdAt").ascending())
                ).map(application -> );
    }
}
