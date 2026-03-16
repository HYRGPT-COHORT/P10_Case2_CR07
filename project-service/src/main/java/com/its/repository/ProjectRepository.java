package com.its.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.its.entity.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer> {

	Optional<Project> findByProjectId(Integer projectId);
	List<Project> findByProjectOwnerId(Integer projectOwnerId);
	
	
	
}
