package com.github.danimend17.qparking.accesshistory.internal;

import com.github.danimend17.qparking.accesshistory.UserParkingAccessHistoryDto;
import com.github.danimend17.qparking.accesshistory.UserParkingAccessHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserParkingAccessHistoryServiceImpl implements UserParkingAccessHistoryService {

    private final UserParkingAccessHistoryRepository userParkingAccessHistoryRepository;
    private final UserParkingAccessHistoryMapper mapper;

    @Override
    public void registerUserParkingAccessHistory(UserParkingAccessHistoryDto userParkingAccessHistoryDto) {
        userParkingAccessHistoryRepository.save(mapper.toModel(userParkingAccessHistoryDto));
    }
}
