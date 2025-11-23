package com.example.freelancing.controller;

import com.example.freelancing.dto.*;
import com.example.freelancing.entity.ProjectStatus;
import com.example.freelancing.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;


    @PostMapping
    public ResponseEntity<ProjectResponseDTO> createProject(@RequestBody ProjectRequestDTO dto) {
        return ResponseEntity.ok(projectService.createProject(dto));
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> getOpenProject(@RequestParam(required = false) ProjectStatus status){
        if(status == ProjectStatus.OPEN){
            return ResponseEntity.ok(projectService.getOpenProject());
        }
        return ResponseEntity.badRequest().build();
    }

    @PostMapping("/{projectId}/bids")
    public ResponseEntity<BidResponseDTO> placeBid(@PathVariable String projectId, @RequestBody BidRequestDTO dto){
        return ResponseEntity.ok(projectService.placeBid(projectId, dto));
    }

    @PostMapping("/{projectId}/select-bid/{bidId}")
    public ResponseEntity<BidResponseDTO> selectBid(@PathVariable String projectId,
                                                    @PathVariable String bidId){
        return ResponseEntity.ok(projectService.selectBid(projectId, bidId));
    }

    @PostMapping("/{projectId}/complete")
    public ResponseEntity<ProjectStatusResponseDTO> completeProject(@PathVariable String projectId){
        return ResponseEntity.ok(projectService.completeProject(projectId));
    }

    @GetMapping("/{projectId}/bids")
    public ResponseEntity<List<BidResponseDTO>> getBidsForProject(@PathVariable String projectId) {
        return ResponseEntity.ok(projectService.getBidsForProject(projectId));
    }
}
