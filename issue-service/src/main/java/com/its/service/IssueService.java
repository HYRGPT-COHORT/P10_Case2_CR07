package com.its.service;

import java.util.List;

import com.its.dto.CreateIssueDto;
import com.its.entity.Issue;

public interface IssueService {

	Issue getIssueDetailsByIssueId(Integer issueId);

	Issue updateIssueDetails(Integer issueId, Issue issue);

	List<Issue> viewAll();

	CreateIssueDto createProject(Issue issue);

	List<Issue> getIssueByProjectId(Integer projectId);

	List<Issue> getIssueByOwnerId(Integer createdBy);

	List<Issue> getIssueByAssigneeId(Integer assignee);

}
