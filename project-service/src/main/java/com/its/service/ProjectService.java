package com.its.service;

import java.util.List;

import com.its.dto.CreateProjectDto;
import com.its.dto.IssuesDto1;
import com.its.entity.Project;

public interface ProjectService {

	Project getProjectDetailsByProjectId(Integer projectId);

	Project updateProjectByProjectId(Integer projectId, Project project);

	Project deleteProById(Integer projectId);

	List<Project> viewAll();

	CreateProjectDto createProject(Project project);

	List<IssuesDto1> getAllIssuesById(Integer projectId);

	List<Project> getAllProjectsByOwnerId(Integer ownerId);
	
	

}
