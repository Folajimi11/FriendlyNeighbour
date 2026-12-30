package com.friendlyNeighbours.data.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment {

    private Contribution contributionId;
    private BigDecimal amount;
    private LocalDateTime datePaid;

    public Contribution getContributionId() {
        return contributionId;
    }

    public void setContributionId(Contribution contributionId) {
        this.contributionId = contributionId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getDatePaid() {
        return datePaid;
    }

    public void setDatePaid(LocalDateTime datePaid) {
        this.datePaid = datePaid;
    }


}
