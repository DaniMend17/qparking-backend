package com.github.danimend17.qparking.parkingroleapplication.internal.application;

import com.github.danimend17.qparking.parking.UserParkingService;
import com.github.danimend17.qparking.parkingrole.ParkingRoleQueryService;
import com.github.danimend17.qparking.parkingrole.ParkingRoleSummaryDto;
import com.github.danimend17.qparking.parkingroleapplication.ParkingRoleApplicationApprovedEvent;
import com.github.danimend17.qparking.parkingroleapplication.internal.domain.ParkingRoleApplication;
import com.github.danimend17.qparking.parkingroleapplication.internal.domain.ParkingRoleApplicationNotFoundException;
import com.github.danimend17.qparking.parkingroleapplication.internal.infrastructure.persistence.ParkingRoleApplicationRepository;
import com.github.danimend17.qparking.parkingroleapplication.internal.web.ParkingRoleApplicationDto;
import com.github.danimend17.qparking.shared.models.PageResult;
import com.github.danimend17.qparking.user.UserService;
import com.github.danimend17.qparking.user.UserSummaryDto;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class UserParkingRoleApplicationServiceImpl implements UserParkingRoleApplicationService {

    private final ParkingRoleApplicationRepository parkingRoleApplicationRepository;
    private final UserParkingService userParkingService;
    private final UserService userService;
    private final ParkingRoleQueryService parkingRoleQueryService;
    private final ApplicationEventPublisher eventPublisher;
    private static final int PAGE_SIZE = 10;

    @Override
    public void approveParkingRoleApplication(Long applicationId) {
        final Long userParkingId = userParkingService.getUserParkingId();
        final ParkingRoleApplication roleApplication = parkingRoleApplicationRepository
                .findPendingApplication(applicationId, userParkingId)
                .orElseThrow(ParkingRoleApplicationNotFoundException::new);

        roleApplication.approveRoleApplication();
        final ParkingRoleApplication acceptedApplication = parkingRoleApplicationRepository.save(roleApplication);

        eventPublisher.publishEvent(new ParkingRoleApplicationApprovedEvent(
                acceptedApplication.getUserId(),
                acceptedApplication.getParkingId(),
                acceptedApplication.getParkingRoleId()
        ));
    }

    @Override
    public void denyParkingRoleApplication(Long applicationId) {
        final Long userParkingId = userParkingService.getUserParkingId();
        final ParkingRoleApplication roleApplication = parkingRoleApplicationRepository
                .findPendingApplication(applicationId, userParkingId)
                .orElseThrow(ParkingRoleApplicationNotFoundException::new);

        roleApplication.denyRoleApplication();
        parkingRoleApplicationRepository.save(roleApplication);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<ParkingRoleApplicationDto> getParkingRoleApplications(int pageNumber) {
        final Long userParkingId = userParkingService.getUserParkingId();

        final Page<ParkingRoleApplication> parkingRoleApplications = parkingRoleApplicationRepository
                .findAllByParkingId(userParkingId, PageRequest.of(pageNumber, PAGE_SIZE));

        final Set<Long> userIds = parkingRoleApplications.getContent().stream()
                .map(ParkingRoleApplication::getUserId)
                .collect(Collectors.toSet());

        final Set<Long> parkingRoleIds = parkingRoleApplications.getContent().stream()
                .map(ParkingRoleApplication::getParkingRoleId)
                .collect(Collectors.toSet());

        final Map<Long, UserSummaryDto> usersById = userService.getAllSummariesWithIds(userIds).stream()
                .collect(Collectors.toMap(UserSummaryDto::userId, Function.identity()));

        final Map<Long, ParkingRoleSummaryDto> parkingRolesById = parkingRoleQueryService
                .getAllParkingRoleNamesWithIds(parkingRoleIds).stream()
                .collect(Collectors.toMap(ParkingRoleSummaryDto::parkingRoleId, Function.identity()));

        final List<ParkingRoleApplicationDto> content = parkingRoleApplications.getContent().stream()
                .map(application -> {
                    final UserSummaryDto userSummaryDto = usersById.get(application.getUserId());
                    final ParkingRoleSummaryDto parkingRoleSummaryDto = parkingRolesById
                            .get(application.getParkingRoleId());

                    return new ParkingRoleApplicationDto(
                            application.getApplicationId(),
                            userSummaryDto.username(),
                            userSummaryDto.phoneNumber(),
                            parkingRoleSummaryDto.parkingRoleName(),
                            application.getApplicationStatus()
                    );
                })
                .toList();
        return new PageResult<>(content,
                parkingRoleApplications.getTotalElements(),
                parkingRoleApplications.getTotalPages(),
                pageNumber
        );
    }
}
