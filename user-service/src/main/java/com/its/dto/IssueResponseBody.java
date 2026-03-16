package com.its.dto;

import java.util.List;

public class IssueResponseBody {
    
    private List<IssuesDto> issues;
    private String message;
    
    public IssueResponseBody() {
    }
    
    public IssueResponseBody(List<IssuesDto> issues, String message) {
        this.issues = issues;
        this.message = message;
    }
    
    public List<IssuesDto> getIssues() {
        return issues;
    }
    
    public void setIssues(List<IssuesDto> issues) {
        this.issues = issues;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
}