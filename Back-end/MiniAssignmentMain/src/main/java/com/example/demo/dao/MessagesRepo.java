package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Messages;

@Repository
public interface MessagesRepo extends JpaRepository<Messages, Long> {
	
	
	public Messages findById(long id);
	
	public List<Messages> findTop10ByLoggedInIdOrderByCreatedDesc(long loggedInUserId);

	@Query("SELECT DISTINCT m.loggedInId FROM Messages m")
	public List<Long> findAllDistinctLoggedInId();
	
	public List<Messages> findByLoggedInId(long loggedInId);
	
	
}
