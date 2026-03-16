package com.its.repository;

import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
//import org.springframework.transaction.annotation.Transactional;

import com.its.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    // For signup validations / lookups
    User findByEmail(String email);

    boolean existsByEmail(String email);

    // Optional (generally avoid plain-text password checks in real apps)
    User findByEmailAndPassword(String email, String password);
}
