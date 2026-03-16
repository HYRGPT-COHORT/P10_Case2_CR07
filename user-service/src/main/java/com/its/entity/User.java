package com.its.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;

@Entity
@Table(
    name = "users"
)
public class User {

	    @Id
	    @TableGenerator(name = "user_gen", initialValue = 1, allocationSize = 1)
	    @GeneratedValue(strategy = GenerationType.TABLE, generator = "user_gen")
	    private Integer userId;

	    private Byte role;           
	    private String email;       
	    private String name;         
	    private String password;     
	    private String profile;      
		public Integer getUserId() {
			return userId;
		}
		public void setUserId(Integer userId) {
			this.userId = userId;
		}
		public Byte getRole() {
			return role;
		}
		public void setRole(Byte role) {
			this.role = role;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		public String getProfile() {
			return profile;
		}
		public void setProfile(String profile) {
			this.profile = profile;
		}
	    
}
