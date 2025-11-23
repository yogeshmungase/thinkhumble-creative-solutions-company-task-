package com.example.freelancing.dto;

import java.util.List;

public class ProjectRequestDTO {
    private String projectId;
    private String clientId;
    private String title;
    private String description;
    private double budget;
    private List<String> skills;

    public ProjectRequestDTO() {
    }

    public ProjectRequestDTO(String projectId, String clientId, String title, String description, double budget, List<String> skills) {
        this.projectId = projectId;
        this.clientId = clientId;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.skills = skills;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }
}
