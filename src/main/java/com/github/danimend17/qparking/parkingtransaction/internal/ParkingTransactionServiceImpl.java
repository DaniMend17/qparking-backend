package com.github.danimend17.qparking.parkingtransaction.internal;

import com.github.danimend17.qparking.parkingtransaction.ParkingTransactionDto;
import com.github.danimend17.qparking.parkingtransaction.ParkingTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class ParkingTransactionServiceImpl implements ParkingTransactionService {

    private final ParkingTransactionRepository parkingTransactionRepository;

    @Override
    public Long addParkingTransaction(ParkingTransactionDto parkingTransactionDto) {
        final ParkingTransaction savedTransaction = parkingTransactionRepository.save(
                ParkingTransaction.builder()
                        .parkingId(parkingTransactionDto.parkingId())
                        .userId(parkingTransactionDto.userId())
                        .transactionValue(parkingTransactionDto.transactionValue())
                        .build()
        );
        return savedTransaction.getTransactionId();
    }
}
