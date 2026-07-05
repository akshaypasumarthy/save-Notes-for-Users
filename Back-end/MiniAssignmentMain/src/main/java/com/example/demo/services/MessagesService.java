package com.example.demo.services;

import java.util.List;
import java.util.Map;

import com.example.demo.entities.Messages;

public interface MessagesService {

	public List<Messages> getAllMessages();
	
	public Messages AddNote(Messages messages,long loggedInUserId);
	
	public List<Messages> get10Messages(long loggedInUserId);

	public Map<String, String> deleteMessages(long id);
	
	public void deleteOldMessages();
}

