package com.github.danimend17.qparking.parking;

import com.github.danimend17.qparking.shared.models.PageResult;

import java.math.BigDecimal;

public interface ParkingQueryService {

    PageResult<ParkingDto> getAllParkings(int pageNumber);

    ParkingDto getParkingById(Long parkingId);

    ParkingDto getParkingByName(String parkingName);

    BigDecimal getParkingCommissionValue(Long parkingId);

}
