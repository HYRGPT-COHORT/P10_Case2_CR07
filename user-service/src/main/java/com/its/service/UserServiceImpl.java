package com.its.service;

import java.util.Collections;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.its.client.IssueFeign;
import com.its.dto.IssuesDto;
import com.its.dto.SignUpResponse;
import com.its.entity.User;
import com.its.exception.EmailAlreadyExistsException;
import com.its.exception.InvalidCredentialsException;
import com.its.exception.UserNotFoundException;
import com.its.repository.UserRepository;


@Service
public class UserServiceImpl implements UserService{
	
	private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
    private IssueFeign issueFeign;

	@Override
	public SignUpResponse signUp(User user) {
		log.info("Attempting to sign up user with email: {}", user.getEmail());
		SignUpResponse signUpResponse = new SignUpResponse();
		User existingUser = userRepository.findByEmail(user.getEmail());
		if(existingUser != null) {
			log.info("Attempting to sign up user with email: {}", user.getEmail());
			throw new EmailAlreadyExistsException("Email already exists. Please use a different email.");
		}
			signUpResponse.setUser(user);
			signUpResponse.setMessage("“Your account is created successfully");
			userRepository.save(user);
			return signUpResponse;
	}

	@Override
    public String login(String email, String password) {
        log.info("Login attempt for email: {}", email);
        
        User user = userRepository.findByEmailAndPassword(email, password);
        if (user != null) {
            log.info("Login successful for user ID: {}", user.getUserId());
            return "Login Successful User ID: " + user.getUserId();
        }
        
        log.warn("Login failed for email: {} - Invalid credentials", email);
        throw new InvalidCredentialsException("Invalid email or password");
    }
	@Override
    public User findUserByUserId(Integer userId) {
        log.info("Fetching user details for userId: {}", userId);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.error("User not found with ID: {}", userId);
                    return new UserNotFoundException("User not found with ID: " + userId);
                });
        
        log.info("Successfully retrieved user with ID: {}", userId);
        return user;
    }

	@Override
    public List<User> viewAll() {
        log.info("Fetching all users");
        
        List<User> users = userRepository.findAll();
        log.info("Retrieved {} users", users.size());
        
        return users;
    }


	@Override
	public List<IssuesDto> getAllIssues(Integer userId) {
	    log.info("Fetching all issues for userId: {}", userId);
	    userRepository.findById(userId)
	            .orElseThrow(() -> {
	                log.error("User not found with ID: {}", userId);
	                return new UserNotFoundException("User not found with ID: " + userId);
	            });
	    
	    ResponseEntity<List<IssuesDto>> responseEntity = issueFeign.getIssuesByUserId(userId);
	    List<IssuesDto> issues = responseEntity.getBody();
	    
	    int issueCount = (issues != null) ? issues.size() : 0;
	    log.info("Retrieved {} issues for userId: {}", issueCount, userId);
	    
	    return (issues != null) ? issues : Collections.emptyList();
	}
	

}
