package com.github.danimend17.qparking.user.internal.application;

import com.github.danimend17.qparking.user.*;
import com.github.danimend17.qparking.user.internal.domain.User;
import com.github.danimend17.qparking.user.internal.infrastructure.persistence.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
@RequiredArgsConstructor
public class UserCreditServiceImpl implements UserCreditService {

    private final UserRepository userRepository;

    @Override
    public void deductCredit(Long userId, BigDecimal credit) {
        final User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        user.deductCredit(credit);
        userRepository.save(user);
    }
}
