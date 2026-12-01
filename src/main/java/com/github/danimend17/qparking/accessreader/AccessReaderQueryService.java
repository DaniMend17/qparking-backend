package com.github.danimend17.qparking.accessreader;

import com.github.danimend17.qparking.shared.models.PageResult;

public interface AccessReaderQueryService {

    PageResult<AccessReaderDto> getParkingReaders(int pageNumber);

    AccessReaderDto getParkingReader(Long readerId, Long parkingId);

    boolean parkingReaderExistsInParking(Long readerId, Long parkingId);

    String getParkingReaderName(Long readerId);

}
