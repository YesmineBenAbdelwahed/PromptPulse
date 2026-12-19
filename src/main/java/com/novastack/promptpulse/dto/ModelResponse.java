package com.novastack.promptpulse.dto;

public class ModelResponse {

    private Long id;
    private String provider;
    private String modelName;
    private Boolean active;

    public ModelResponse() {
    }

    public ModelResponse(Long id, String provider,
                         String modelName, Boolean active) {
        this.id = id;
        this.provider = provider;
        this.modelName = modelName;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
