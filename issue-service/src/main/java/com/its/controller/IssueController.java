package com.its.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.dto.CreateIssueDto;
import com.its.entity.Issue;
import com.its.service.IssueService;

@RestController
@RequestMapping("${endpoint.issue.root}")
public class IssueController {
	
	@Autowired
	IssueService issueService;
	
	@GetMapping("${endpoint.issue.getById}")
	public ResponseEntity<Issue> getIssueDetailsByIssueId(@PathVariable Integer issueId) {
	    Issue issue = issueService.getIssueDetailsByIssueId(issueId);
	    return ResponseEntity.ok(issue);
	}
	
	@PutMapping("${endpoint.issue.update}")
	public ResponseEntity<?> updateIssueDetails(@PathVariable Integer issueId, @RequestBody Issue issue) {
	    issueService.updateIssueDetails(issueId, issue);
	    return ResponseEntity.ok("Issue ID " + issueId + " updated successfully");
	}

	@GetMapping("${endpoint.issue.viewAll}")
	public ResponseEntity<List<Issue>> viewAll() {
	    List<Issue> issues = issueService.viewAll();
	    return ResponseEntity.ok(issues);
	}
	
	@PostMapping("${endpoint.issue.create}")
	public ResponseEntity<CreateIssueDto> createIssue (@RequestBody Issue issue) {
		CreateIssueDto issue2 = issueService.createProject(issue);
		if(issue2 != null) {
			return ResponseEntity.status(HttpStatus.CREATED).body(issue2);
		}else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@GetMapping("${endpoint.issue.byProject}")
	public ResponseEntity<List<Issue>> getIssuesByProjectId(@PathVariable Integer projectId) {
	    List<Issue> issues = issueService.getIssueByProjectId(projectId);
	    return ResponseEntity.ok(issues);
	}

	@GetMapping("${endpoint.issue.byCreator}")
	public ResponseEntity<List<Issue>> getIssuesByOwnerId(@PathVariable Integer createdBy) {
	    List<Issue> issues = issueService.getIssueByOwnerId(createdBy);
	    return ResponseEntity.ok(issues);
	}

	@GetMapping("${endpoint.issue.byAssignee}")
	public ResponseEntity<List<Issue>> getIssuesByAssigneeId(@PathVariable Integer assignee) {
	    List<Issue> issues = issueService.getIssueByAssigneeId(assignee);
	    return ResponseEntity.ok(issues);
	}
}
