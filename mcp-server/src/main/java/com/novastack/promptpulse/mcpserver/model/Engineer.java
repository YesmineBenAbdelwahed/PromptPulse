package com.novastack.promptpulse.mcpserver.model;

import jakarta.persistence.*;

@Entity
@Table(name = "engineers")
public class Engineer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    private String team;

    @Column(name = "monthly_token_limit")
    private Integer monthlyTokenLimit;

    private Boolean active;

    public Engineer() {
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getTeam() {
        return team;
    }

    public Integer getMonthlyTokenLimit() {
        return monthlyTokenLimit;
    }

    public Boolean getActive() {
        return active;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public void setMonthlyTokenLimit(Integer monthlyTokenLimit) {
        this.monthlyTokenLimit = monthlyTokenLimit;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}