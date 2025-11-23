package com.example.freelancing.dto;

import com.example.freelancing.entity.ProjectStatus;

public class ProjectStatusResponseDTO {
    private String projectId;
    private ProjectStatus status;

    public ProjectStatusResponseDTO() {
    }

    public ProjectStatusResponseDTO(String projectId, ProjectStatus status) {
        this.projectId = projectId;
        this.status = status;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }
}
