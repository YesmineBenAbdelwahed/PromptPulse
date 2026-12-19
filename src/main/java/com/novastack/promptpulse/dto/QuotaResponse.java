package com.novastack.promptpulse.dto;

public class QuotaResponse {

    private Long engineerId;
    private String engineerName;
    private Long consumedTokens;
    private Long remainingTokens;
    private Double usagePercentage;
    private String status;

    public QuotaResponse(Long engineerId, String engineerName,
                         Long consumedTokens, Long remainingTokens,
                         Double usagePercentage, String status) {
        this.engineerId = engineerId;
        this.engineerName = engineerName;
        this.consumedTokens = consumedTokens;
        this.remainingTokens = remainingTokens;
        this.usagePercentage = usagePercentage;
        this.status = status;
    }

    public Long getEngineerId() {
        return engineerId;
    }

    public String getEngineerName() {
        return engineerName;
    }

    public Long getConsumedTokens() {
        return consumedTokens;
    }

    public Long getRemainingTokens() {
        return remainingTokens;
    }

    public Double getUsagePercentage() {
        return usagePercentage;
    }

    public String getStatus() {
        return status;
    }
}