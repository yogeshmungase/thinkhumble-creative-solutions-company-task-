package com.example.freelancing.entity;

import com.example.freelancing.dto.BidRequestDTO;
import com.example.freelancing.dto.BidResponseDTO;
import com.example.freelancing.dto.ProjectRequestDTO;
import com.example.freelancing.dto.ProjectResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {

    // when data is comming from dto where data to converted to Entity
    // DTO TO Entity
    public Project toEntity(ProjectRequestDTO dto){
        Project project = new Project();
        project.setProjectId(dto.getProjectId());
        project.setClientId(dto.getClientId());
        project.setTitle(dto.getTitle());
        project.setDescription(dto.getDescription());
        project.setBudget(dto.getBudget());
        project.setSkills(dto.getSkills());
        project.setStatus(ProjectStatus.OPEN);
        return project;
    }

    // when response is coming in project Entity here we convert it to ProjectResponseDto
    public ProjectResponseDTO toDTO(Project project){
        ProjectResponseDTO responseDTO = new ProjectResponseDTO();
        responseDTO.setProjectId(project.getProjectId());
        responseDTO.setClientId(project.getClientId());
        responseDTO.setTitle(project.getTitle());
        responseDTO.setDescription(project.getDescription());
        responseDTO.setBudget(project.getBudget());
        responseDTO.setSkills(project.getSkills());
        responseDTO.setStatus(project.getStatus());
        return responseDTO;
    }

    // convert dto to entity
    public Bid toEntity(BidRequestDTO bidRequestDTO, Project project){
        Bid bid = new Bid();
        bid.setFreelancerId(bidRequestDTO.getFreelancerId());
        bid.setBidAmount(bidRequestDTO.getBidAmount());
        bid.setDeliveryDays(bidRequestDTO.getDeliveryDays());
        bid.setStatus(BidStatus.PENDING);
        bid.setProject(project);
        return bid;
    }


    // convert entity to dto
    public BidResponseDTO toDTO(Bid bidEntity){
        BidResponseDTO bidResponseDTO = new BidResponseDTO();
        bidResponseDTO.setBidId(bidEntity.getBidId());
        bidResponseDTO.setFreelancerId(bidEntity.getFreelancerId());
        bidResponseDTO.setBidAmount(bidEntity.getBidAmount());
        bidResponseDTO.setDeliveryDays(bidEntity.getDeliveryDays());
        bidResponseDTO.setStatus(bidEntity.getStatus());
        return bidResponseDTO;
    }
}
