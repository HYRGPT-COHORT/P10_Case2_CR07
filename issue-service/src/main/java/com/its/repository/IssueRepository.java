package com.its.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.its.entity.Issue;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Integer>{

	Optional<Issue> findByIssueId(Integer issueId);

	List<Issue> findByProjectId(Integer projectId);

	List<Issue> findByCreatedBy(Integer createdBy);

	List<Issue>findByAssignee(Integer assignee);

}
