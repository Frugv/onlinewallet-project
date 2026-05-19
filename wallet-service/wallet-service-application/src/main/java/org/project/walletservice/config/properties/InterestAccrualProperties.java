package org.project.walletservice.config.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "interest.accrual")
public class InterestAccrualProperties {

    private BigDecimal interestMonthlyRate;
    private BigDecimal interestWithdrawalRate;
    private BigDecimal interestTransferRate;
    private UUID defaultUserId;
    private String cron;

    public BigDecimal getInterestMonthlyRate() {
        return interestMonthlyRate.divide(BigDecimal.valueOf(100), RoundingMode.HALF_UP);
    }

    public BigDecimal getInterestWithdrawalRate() {
        return interestWithdrawalRate.divide(BigDecimal.valueOf(100), RoundingMode.HALF_UP);
    }

    public BigDecimal getInterestTransferRate() {
        return interestTransferRate.divide(BigDecimal.valueOf(100), RoundingMode.HALF_UP);
    }
}
