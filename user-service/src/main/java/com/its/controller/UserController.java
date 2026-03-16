package com.its.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.its.dto.IssuesDto;
import com.its.dto.SignInDto;
import com.its.dto.SignUpResponse;
import com.its.entity.User;
import com.its.service.UserService;

@RestController
@RequestMapping("${endpoint.user.root}")
public class UserController {
 
 @Autowired
 UserService userService;
 
 @GetMapping("${endpoint.user.viewAll}")
 public ResponseEntity<List<User>> viewAll() {
     List<User> users = userService.viewAll();
     return ResponseEntity.ok(users);
 }
 
 @PostMapping("${endpoint.user.signup}")
 public ResponseEntity<SignUpResponse> signUp(@RequestBody User user) {
     SignUpResponse user2 = userService.signUp(user);
     if (user2 != null) {
         return ResponseEntity.status(HttpStatus.CREATED).body(user2);
     } else {
         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
     }
 }
 
 @PostMapping("${endpoint.user.login}")
 public ResponseEntity<String> login(@RequestBody SignInDto signInDto) {
     String loginResult = userService.login(signInDto.getEmail(), signInDto.getPassword());
     if (loginResult != null) {
         return ResponseEntity.ok(loginResult);
     } else {
         return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                 .body("Invalid Credentials");
     }
 }
 
 @GetMapping("${endpoint.user.getById}")
 public ResponseEntity<?> findUserByUserId(@PathVariable Integer userId) {
     User user = userService.findUserByUserId(userId);
     if (user != null) {
         return ResponseEntity.ok(user);
     } else {
         return ResponseEntity.status(HttpStatus.NOT_FOUND)
                 .body("User ID " + userId + " not found");
     }
 }
 
 @GetMapping("${endpoint.user.issues}")
 public ResponseEntity<?> getIssuesByUserId(@PathVariable Integer userId) {
     List<IssuesDto> issues = userService.getAllIssues(userId);
     
     if (issues.isEmpty()) {
         return ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body(Map.of("message", "No issues found for user ID: " + userId));
     }
     
     return ResponseEntity.ok(issues);
 }
 
}

