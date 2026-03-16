package com.its.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.dto.CreateProjectDto;
import com.its.dto.IssuesDto1;
import com.its.entity.Project;
import com.its.service.ProjectService;

@RestController
@RequestMapping("${endpoint.project.root}")
public class ProjectController {
    
    @Autowired
    ProjectService projectService;
    
    @GetMapping("${endpoint.project.getById}")
    public ResponseEntity<?> getProjectDetailsByProId(@PathVariable Integer projectId) {
        Project project = projectService.getProjectDetailsByProjectId(projectId);
        if (project != null) {
            return ResponseEntity.ok(project);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Project ID " + projectId + " not found");
        }
    }
    
    @PutMapping("${endpoint.project.update}")
    public ResponseEntity<?> updateProjectByProId(@PathVariable Integer projectId, @RequestBody Project project) {
        Project updatedProject = projectService.updateProjectByProjectId(projectId, project);
        if (updatedProject != null) {
            return ResponseEntity.ok("Project ID " + projectId + " updated successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Project ID " + projectId + " not found");
        }
    }
    
    @DeleteMapping("${endpoint.project.delete}")
    public ResponseEntity<?> deleteProjectById(@PathVariable Integer projectId) {
        Project deletedProject = projectService.deleteProById(projectId);
        if (deletedProject != null) {
            return ResponseEntity.ok("Project ID " + projectId + " deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Project ID " + projectId + " not found");
        }
    }
    
    @GetMapping("${endpoint.project.viewAll}")
    public ResponseEntity<List<Project>> viewAll() {
        List<Project> projects = projectService.viewAll();
        return ResponseEntity.ok(projects);
    }
    
    @PostMapping("${endpoint.project.create}")
    public ResponseEntity<CreateProjectDto> createProject(@RequestBody Project project) {
        CreateProjectDto project2 = projectService.createProject(project);
        if (project2 != null) {
            return ResponseEntity.status(HttpStatus.CREATED).body(project2);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("${endpoint.project.issues}")
    public ResponseEntity<?> getIssuesByProjectId(@PathVariable Integer projectId) {
        List<IssuesDto1> issues = projectService.getAllIssuesById(projectId);
        if (issues != null && !issues.isEmpty()) {
            return ResponseEntity.ok(issues);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Project ID " + projectId + " not found");
        }
    }


    @GetMapping("${endpoint.project.byOwner}")
    public ResponseEntity<?> getAllProjectsByOwnerId(@PathVariable Integer ownerId) {
        List<Project> projects = projectService.getAllProjectsByOwnerId(ownerId);
        if (projects != null && !projects.isEmpty()) {
            return ResponseEntity.ok(projects);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Project ID " + ownerId + " not found");
        }
    }
}

