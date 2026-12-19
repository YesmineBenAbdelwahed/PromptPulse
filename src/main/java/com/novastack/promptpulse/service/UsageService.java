package com.novastack.promptpulse.service;

import com.novastack.promptpulse.dto.UsageResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.LlmModelRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsageService {

    private final UsageLogRepository usageLogRepository;
    private final EngineerRepository engineerRepository;
    private final LlmModelRepository llmModelRepository;

    public UsageService(UsageLogRepository usageLogRepository,
                        EngineerRepository engineerRepository,
                        LlmModelRepository llmModelRepository) {
        this.usageLogRepository = usageLogRepository;
        this.engineerRepository = engineerRepository;
        this.llmModelRepository = llmModelRepository;
    }

    public List<UsageResponse> getAllUsages() {
        return usageLogRepository.findAll()
                .stream()
                .map(usage -> new UsageResponse(
                        usage.getId(),
                        usage.getEngineer().getFullName(),
                        usage.getModel().getModelName(),
                        usage.getInputTokens(),
                        usage.getOutputTokens(),
                        usage.getPurpose(),
                        usage.getUsedAt()
                ))
                .toList();
    }

    @Transactional
    public UsageLog recordUsage(Long engineerId, Long modelId,
                                Integer inputTokens, Integer outputTokens,
                                String purpose) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Engineer not found"));

        LlmModel model = llmModelRepository.findById(modelId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Model not found"));

        if (!Boolean.TRUE.equals(engineer.getActive())) {
            throw new IllegalArgumentException("Engineer is not active");
        }

        if (!Boolean.TRUE.equals(model.getActive())) {
            throw new IllegalArgumentException("Model is not active");
        }

        if (inputTokens == null || outputTokens == null
                || inputTokens < 0 || outputTokens < 0) {
            throw new IllegalArgumentException("Token quantities must be non-negative");
        }

        UsageLog usageLog = new UsageLog(
                engineer, model, inputTokens, outputTokens,
                purpose, LocalDateTime.now()
        );

        return usageLogRepository.save(usageLog);
    }

    public Long getMonthlyTokens(Long engineerId) {
        return usageLogRepository.getMonthlyTokensByEngineer(engineerId);
    }
}
