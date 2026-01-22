package org.project.walletservice.job;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.project.walletservice.service.InterestAccrualService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class InterestAccrualJob {

    private final InterestAccrualService interestAccrualService;

    @Scheduled(cron = "0 0 1 1 * *")
    public void runInterestAccrualJob() {
        interestAccrualService.accrueMonthlyInterest();
    }
}
