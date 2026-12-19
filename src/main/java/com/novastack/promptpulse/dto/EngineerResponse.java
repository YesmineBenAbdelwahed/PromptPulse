package com.novastack.promptpulse.dto;

public class EngineerResponse {

    private Long id;
    private String fullName;
    private String team;
    private Integer monthlyTokenLimit;
    private Boolean active;

    public EngineerResponse() {
    }

    public EngineerResponse(Long id, String fullName, String team,
                            Integer monthlyTokenLimit, Boolean active) {
        this.id = id;
        this.fullName = fullName;
        this.team = team;
        this.monthlyTokenLimit = monthlyTokenLimit;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public Integer getMonthlyTokenLimit() {
        return monthlyTokenLimit;
    }

    public void setMonthlyTokenLimit(Integer monthlyTokenLimit) {
        this.monthlyTokenLimit = monthlyTokenLimit;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
