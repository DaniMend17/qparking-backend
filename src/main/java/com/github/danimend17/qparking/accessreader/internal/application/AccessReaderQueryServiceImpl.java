package com.github.danimend17.qparking.accessreader.internal.application;

import com.github.danimend17.qparking.accessreader.AccessReaderDto;
import com.github.danimend17.qparking.accessreader.AccessReaderQueryService;
import com.github.danimend17.qparking.accessreader.ReaderNotFoundException;
import com.github.danimend17.qparking.accessreader.internal.web.AccessReaderMapper;
import com.github.danimend17.qparking.accessreader.internal.infrastructure.persistence.AccessReaderRepository;
import com.github.danimend17.qparking.parking.UserParkingService;
import com.github.danimend17.qparking.shared.models.PageResult;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class AccessReaderQueryServiceImpl implements AccessReaderQueryService {

    private final AccessReaderRepository accessReaderRepository;
    private final AccessReaderMapper mapper;
    private final UserParkingService userParkingService;
    private static final int PAGE_SIZE = 10;

    @Override
    public PageResult<AccessReaderDto> getParkingReaders(int pageNumber) {
        final Page<AccessReaderDto> accessReaderPage = accessReaderRepository
                .findAllByParkingId(userParkingService.getUserParkingId(),
                        PageRequest.of(pageNumber, PAGE_SIZE, Sort.by("readerId")))
                .map(mapper::toDto);

        return PageResult.fromPage(accessReaderPage);
    }

    @Override
    public AccessReaderDto getParkingReader(Long readerId, Long parkingId) {
        return accessReaderRepository
                .findByReaderIdAndParkingId(readerId, parkingId)
                .map(mapper::toDto)
                .orElseThrow(() -> new ReaderNotFoundException(readerId));
    }

    @Override
    public boolean parkingReaderExistsInParking(Long readerId, Long parkingId) {
        return accessReaderRepository.existsByReaderIdAndParkingId(readerId, parkingId);
    }

    @Override
    public String getParkingReaderName(Long readerId) {
        return accessReaderRepository.findAccessNameByReaderId(readerId)
                .orElseThrow(() -> new ReaderNotFoundException(readerId));
    }

}
