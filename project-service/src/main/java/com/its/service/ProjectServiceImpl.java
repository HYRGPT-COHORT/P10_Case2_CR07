package com.its.service;

import java.util.Collections;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.its.client.IssueFeign;
import com.its.dto.CreateProjectDto;
import com.its.dto.IssuesDto1;
import com.its.entity.Project;
import com.its.exception.ProjectNotFoundException;
import com.its.repository.ProjectRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private static final Logger log = LoggerFactory.getLogger(ProjectServiceImpl.class);

    @Autowired
    private ProjectRepository projectRepository;
    
    @Autowired
    private IssueFeign issueFeign;

    @Override
    public Project getProjectDetailsByProjectId(Integer projectId) {
        log.info("Fetching project details for projectId: {}", projectId);
        
        Project project = projectRepository.findByProjectId(projectId)
                .orElseThrow(() -> {
                    log.error("Project not found with ID: {}", projectId);
                    return new ProjectNotFoundException("Project not found with ID: " + projectId);
                });
        
        log.info("Successfully retrieved project with ID: {}", projectId);
        return project;
    }

    @Override
    @Transactional
    public Project updateProjectByProjectId(Integer projectId, Project project) {
        log.info("Updating project with projectId: {}", projectId);
        
        projectRepository.findByProjectId(projectId)
                .orElseThrow(() -> {
                    log.error("Project not found with ID: {}", projectId);
                    return new ProjectNotFoundException("Project not found with ID: " + projectId);
                });
        
        project.setProjectId(projectId);
        Project updatedProject = projectRepository.save(project);
        
        log.info("Successfully updated project with ID: {}", projectId);
        return updatedProject;
    }

    @Override
    @Transactional
    public Project deleteProById(Integer projectId) {
        log.info("Deleting project with projectId: {}", projectId);
        
        Project project = projectRepository.findByProjectId(projectId)
                .orElseThrow(() -> {
                    log.error("Project not found with ID: {}", projectId);
                    return new ProjectNotFoundException("Project not found with ID: " + projectId);
                });
        
        projectRepository.delete(project);
        log.info("Successfully deleted project with ID: {}", projectId);
        return project;
    }

    @Override
    public List<Project> viewAll() {
        log.info("Fetching all projects");
        
        List<Project> projects = projectRepository.findAll();
        log.info("Retrieved {} projects", projects.size());
        
        return projects;
    }

    @Override
    @Transactional
    public CreateProjectDto createProject(Project project) {
        log.info("Creating new project with name: {}", project.getProjectName());
        
        Project savedProject = projectRepository.save(project);
        log.info("Project created successfully with ID: {}", savedProject.getProjectId());
        
        CreateProjectDto createProjectDto = new CreateProjectDto();
        createProjectDto.setProject(savedProject);
        createProjectDto.setMessage("Your project is created successfully");
        
        return createProjectDto;
    }

    @Override
    public List<IssuesDto1> getAllIssuesById(Integer projectId) {
        log.info("Fetching all issues for projectId: {}", projectId);
        
        projectRepository.findByProjectId(projectId)
                .orElseThrow(() -> {
                    log.error("Project not found with ID: {}", projectId);
                    return new ProjectNotFoundException("Project not found with ID: " + projectId);
                });
        
        try {
            ResponseEntity<List<IssuesDto1>> responseEntity = issueFeign.getIssuesByProjectId(projectId);
            List<IssuesDto1> issues = responseEntity.getBody();
            
            int issueCount = (issues != null) ? issues.size() : 0;
            log.info("Retrieved {} issues for projectId: {}", issueCount, projectId);
            
            return (issues != null) ? issues : Collections.emptyList();
        } catch (Exception e) {
            log.error("Error fetching issues for projectId: {}", projectId, e);
            throw e;
        }
    }


    @Override
    public List<Project> getAllProjectsByOwnerId(Integer projectOwnerId) {
        log.info("Fetching all projects for projectOwnerId: {}", projectOwnerId);
        
        List<Project> projects = projectRepository.findByProjectOwnerId(projectOwnerId);
        log.info("Retrieved {} projects for projectOwnerId: {}", projects.size(), projectOwnerId);
        
        return projects;
    }
}


