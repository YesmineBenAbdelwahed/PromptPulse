package com.novastack.promptpulse.dto;

public class AiAskResponse {

    private String answer;
    private String conversationId;

    public AiAskResponse() {
    }

    public AiAskResponse(String answer, String conversationId) {
        this.answer = answer;
        this.conversationId = conversationId;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getConversationId() {
        return conversationId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }
}
