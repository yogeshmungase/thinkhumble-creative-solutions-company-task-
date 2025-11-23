package com.example.freelancing.service;

import com.example.freelancing.dto.*;
import com.example.freelancing.entity.*;
import com.example.freelancing.repository.BidRepository;
import com.example.freelancing.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private BidRepository bidRepository;
    @Autowired
    private ProjectMapper projectMapper;

    public ProjectResponseDTO createProject(ProjectRequestDTO dto){
        Project project = projectMapper.toEntity(dto);
        Project saveProject = projectRepository.save(project);
        return projectMapper.toDTO(saveProject);
    }

    public List<ProjectResponseDTO> getOpenProject(){
        return projectRepository.findByStatus(ProjectStatus.OPEN)
                .stream()
                .map(projectMapper::toDTO)
                .collect(Collectors.toList());
    }

    public BidResponseDTO placeBid(String projectId, BidRequestDTO dto){
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found " + projectId));

        if(project.getStatus() != ProjectStatus.OPEN){
            throw new RuntimeException("Cannot place bid. Project is not OPEN");
        }

        Bid bid = projectMapper.toEntity(dto, project);
        Bid saveBid = bidRepository.save(bid);
        return projectMapper.toDTO(saveBid);

    }

    public BidResponseDTO selectBid(String projectId, String bidId){
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project Not found " + projectId));

        if(project.getStatus() != ProjectStatus.OPEN){
            throw new RuntimeException("Project is not OPEN for bid selection");
        }

       Bid selected = bidRepository.findById(bidId)
               .orElseThrow(() -> new RuntimeException("Bid not found"));

        selected.setStatus(BidStatus.ACCEPTED);
        bidRepository.save(selected);

        bidRepository.findByProject_ProjectId(projectId).forEach(b->{
            if(!b.getBidId().equals(bidId)){
                b.setStatus(BidStatus.REJECTED);
                bidRepository.save(b);
            }
        });

        project.setStatus(ProjectStatus.IN_PROGRESS);
        projectRepository.save(project);

        BidResponseDTO bidResponseDTO = projectMapper.toDTO(selected);
        return bidResponseDTO;


    }

    public ProjectStatusResponseDTO completeProject(String projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        project.setStatus(ProjectStatus.COMPLETED);
        projectRepository.save(project);

        return new ProjectStatusResponseDTO(projectId, ProjectStatus.COMPLETED);
    }

    public List<BidResponseDTO> getBidsForProject(String projectId) {
        return bidRepository.findByProject_ProjectId(projectId)
                .stream()
                .map(projectMapper::toDTO)
                .toList();
    }
}
