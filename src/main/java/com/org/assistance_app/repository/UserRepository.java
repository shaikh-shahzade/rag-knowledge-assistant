package com.org.assistance_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.assistance_app.entity.User;

public interface UserRepository extends JpaRepository<User , Long > {
    
}
