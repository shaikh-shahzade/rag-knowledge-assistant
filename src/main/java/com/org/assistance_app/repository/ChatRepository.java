package com.org.assistance_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.assistance_app.entity.ChatMessage;
import com.org.assistance_app.entity.User;

public interface ChatRepository extends JpaRepository<ChatMessage , Long> {

    ChatMessage findAllByUser(User user);

    
} 
