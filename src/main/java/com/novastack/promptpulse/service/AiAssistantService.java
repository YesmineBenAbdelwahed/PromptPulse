package com.novastack.promptpulse.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AiAssistantService {

    private final ChatClient chatClient;

    public AiAssistantService(
            ChatClient.Builder chatClientBuilder,
            SessionService sessionService,
            SyncMcpToolCallbackProvider mcpToolCallbackProvider) {

        this.chatClient = chatClientBuilder
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService).build()
                )
                .defaultTools(mcpToolCallbackProvider)
                .build();
    }

    public String generateAnswer(String question, String conversationId) {

        return chatClient.prompt()
                .system("""
                        You are PromptPulse, an AI assistant
                        specialized in helping users understand
                        and monitor their AI token usage.

                        Answer questions clearly and helpfully.
                        Never invent database usage figures.
                        Use the available MCP tools to retrieve
                        database information when needed.
                        If you do not have access to the required
                        data, explain that clearly.
                        """)
                .user(question)
                .advisors(SessionAdvisors.session(conversationId))
                .call()
                .content();
    }

    public Flux<String> generateStream(
            String question,
            String conversationId) {

        return chatClient.prompt()
                .system("""
                        You are PromptPulse, an AI assistant
                        specialized in helping users understand
                        and monitor their AI token usage.

                        Answer questions clearly and helpfully.
                        Never invent database usage figures.
                        Use the available MCP tools to retrieve
                        database information when needed.
                        If you do not have access to the required
                        data, explain that clearly.
                        """)
                .user(question)
                .advisors(SessionAdvisors.session(conversationId))
                .stream()
                .content();
    }
}
