package com.novastack.promptpulse.service;

import com.novastack.promptpulse.dto.EngineerResponse;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.repository.EngineerRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EngineerService {

    private final EngineerRepository engineerRepository;
    private final UsageService usageService;

    public EngineerService(EngineerRepository engineerRepository,
                           UsageService usageService) {
        this.engineerRepository = engineerRepository;
        this.usageService = usageService;
    }

    public List<EngineerResponse> getAllEngineers() {
        return engineerRepository.findAll()
                .stream()
                .map(engineer -> new EngineerResponse(
                        engineer.getId(),
                        engineer.getFullName(),
                        engineer.getTeam(),
                        engineer.getMonthlyTokenLimit(),
                        engineer.getActive()
                ))
                .toList();
    }

    public QuotaResponse getEngineerQuota(Long id) {

        Engineer engineer = engineerRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Engineer not found"));

        Long consumedTokens = usageService.getMonthlyTokens(id);

        if (consumedTokens == null) {
            consumedTokens = 0L;
        }

        Long limit = engineer.getMonthlyTokenLimit().longValue();

        Long remainingTokens = limit - consumedTokens;

        Double usagePercentage =
                (consumedTokens.doubleValue() / limit) * 100;

        String status;

        if (usagePercentage >= 100) {
            status = "Quota reached";
        } else if (usagePercentage >= 80) {
            status = "Near limit";
        } else {
            status = "Normal";
        }

        return new QuotaResponse(
                engineer.getId(),
                engineer.getFullName(),
                consumedTokens,
                remainingTokens,
                usagePercentage,
                status
        );
    }
}