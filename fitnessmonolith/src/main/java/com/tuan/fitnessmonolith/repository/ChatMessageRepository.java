package com.tuan.fitnessmonolith.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tuan.fitnessmonolith.entity.ChatMessage;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage,Long>
{

    List<ChatMessage> findByUserIdOrderByCreatedAtAsc(Long userId);
} 
