package com.its.dto;

import com.its.entity.Issue;

public class CreateIssueDto {
	
	String message;
	Issue issue;
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Issue getIssue() {
		return issue;
	}
	public void setIssue(Issue issue) {
		this.issue = issue;
	}
	
	
}
