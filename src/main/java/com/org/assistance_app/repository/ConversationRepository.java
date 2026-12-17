package com.org.assistance_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.org.assistance_app.entity.ChatConversation;

public interface ConversationRepository extends JpaRepository<ChatConversation, Long>{
    
} 
