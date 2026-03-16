package com.its.service;

import java.util.List;

import com.its.dto.IssuesDto;
import com.its.dto.SignUpResponse;
import com.its.entity.User;

public interface UserService {
	
	SignUpResponse signUp(User user);
	String login(String email, String password);
	User findUserByUserId(Integer userId);
	List<User> viewAll();
	List<IssuesDto> getAllIssues(Integer userId);

}
