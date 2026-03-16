package com.its.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.its.dto.CreateIssueDto;
import com.its.entity.Issue;
import com.its.exception.GlobalException;
import com.its.exception.IssueNotFoundException;
import com.its.repository.IssueRepository;




@Service
public class IssueServiceImpl implements IssueService{
	
	@Autowired
	IssueRepository issueRepository;
	
	private static final Logger log = LoggerFactory.getLogger(IssueServiceImpl.class);

	@Override
	public Issue getIssueDetailsByIssueId(Integer issueId) {
		 log.info("Fetching issue details for issueId: {}", issueId);
		 Issue issue = issueRepository.findByIssueId(issueId)
		            .orElseThrow(() -> {
		                log.error("Issue not found with ID: {}", issueId);
		                return new IssueNotFoundException("Issue not found with ID: " + issueId);
		            });
		    
		    log.info("Successfully retrieved issue with ID: {}", issueId);
		    return issue;
		}

	@Override
	public Issue updateIssueDetails(Integer issueId, Issue issue) {
		log.info("Updating issue details for issueId: {}", issueId);
	    Issue existingIssue = issueRepository.findByIssueId(issueId)
	            .orElseThrow(() -> new IssueNotFoundException("Issue not found with ID: " + issueId));
	    
	    existingIssue.setAssignee(issue.getAssignee());
	    existingIssue.setDescription(issue.getDescription());
	    existingIssue.setSummary(issue.getSummary());
	    existingIssue.setPriority(issue.getPriority());
	    existingIssue.setStatus(issue.getStatus());
	    existingIssue.setSprint(issue.getSprint());
	    existingIssue.setStoryPoint(issue.getStoryPoint());
	    existingIssue.setTags(issue.getTags());
	    existingIssue.setType(issue.getType());
	    existingIssue.setLastUpdated(LocalDate.now());
	    
	    return issueRepository.save(existingIssue);
	}

	@Override
	public List<Issue> viewAll() {
		return issueRepository.findAll();
	}

	@Override
	public CreateIssueDto createProject(Issue issue) {
		CreateIssueDto createIssue = new CreateIssueDto();
				createIssue.setIssue(issue);
				createIssue.setMessage("“Your issue is created successfully");
				issueRepository.save(issue);
				return createIssue;
		
	}

	@Override
	public List<Issue> getIssueByProjectId(Integer projectId) {
		log.info("Fetching issues for projectId: {}", projectId);
	    return issueRepository.findByProjectId(projectId);
	}

	@Override
	public List<Issue> getIssueByOwnerId(Integer createdBy) {
		 log.info("Fetching issues for createdBy: {}", createdBy);
	    return issueRepository.findByCreatedBy(createdBy);
	}

	@Override
	public List<Issue> getIssueByAssigneeId(Integer assignee) {
		log.info("Fetching issues for assignee: {}", assignee);
	    return issueRepository.findByAssignee(assignee);
	}

}
