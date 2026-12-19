package com.novastack.promptpulse.mcpserver.tools;

import com.novastack.promptpulse.mcpserver.model.Engineer;
import com.novastack.promptpulse.mcpserver.model.UsageLog;
import com.novastack.promptpulse.mcpserver.repository.EngineerRepository;
import com.novastack.promptpulse.mcpserver.repository.UsageLogRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

@Component
public class MonthlyUsageTools {

    private final EngineerRepository engineerRepository;
    private final UsageLogRepository usageLogRepository;

    public MonthlyUsageTools(
            EngineerRepository engineerRepository,
            UsageLogRepository usageLogRepository) {
        this.engineerRepository = engineerRepository;
        this.usageLogRepository = usageLogRepository;
    }

    @McpTool(
            name = "getMonthlyUsage",
            description = "Get the current month's token usage, quota, remaining tokens and status for an engineer."
    )
    public String getMonthlyUsage(
            @McpToolParam(description = "The engineer's full name")
            String engineerFullName) {

        Engineer engineer = engineerRepository
                .findByFullName(engineerFullName)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Engineer not found: " + engineerFullName
                ));

        YearMonth currentMonth = YearMonth.now();

        LocalDateTime start = currentMonth.atDay(1).atStartOfDay();
        LocalDateTime end = currentMonth.plusMonths(1).atDay(1).atStartOfDay();

        List<UsageLog> logs =
                usageLogRepository
                        .findByEngineerAndUsedAtGreaterThanEqualAndUsedAtLessThan(
                                engineer, start, end
                        );

        int consumedTokens = logs.stream()
                .mapToInt(log -> log.getInputTokens() + log.getOutputTokens())
                .sum();

        int quota = engineer.getMonthlyTokenLimit();
        int remainingTokens = Math.max(0, quota - consumedTokens);

        String status;

        if (consumedTokens >= quota) {
            status = "Quota reached";
        } else if (consumedTokens >= quota * 0.8) {
            status = "Near limit";
        } else {
            status = "Normal";
        }

        return "Engineer: " + engineer.getFullName()
                + "\nMonth: " + currentMonth
                + "\nConsumed tokens: " + consumedTokens
                + "\nMonthly quota: " + quota
                + "\nRemaining tokens: " + remainingTokens
                + "\nStatus: " + status;
    }
}