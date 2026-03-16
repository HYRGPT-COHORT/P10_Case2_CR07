package com.its.dto;

import com.its.entity.Project;

public class CreateProjectDto {
	
	private String message;
	private Project project;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Project getProject() {
		return project;
	}
	public void setProject(Project project) {
		this.project = project;
	}
	
	

}
