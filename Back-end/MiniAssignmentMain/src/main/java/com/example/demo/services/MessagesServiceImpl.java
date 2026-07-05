package com.example.demo.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.demo.dao.MessagesRepo;
import com.example.demo.entities.Messages;

import java.time.LocalDateTime;

@Component
@Service
public class MessagesServiceImpl implements MessagesService {

	@Autowired
	private MessagesRepo messagesRepo;

	@Override
	public List<Messages> getAllMessages() {

		return (List<Messages>) messagesRepo.findAll();
	}

	@Override
	public Messages AddNote(Messages messages, long loggedInUserId) {
		Map<String, String> res = new HashMap<>();

		messages.setLoggedInId(loggedInUserId);
		;
		messages.setCreated(LocalDateTime.now());
		messages.setEdited(LocalDateTime.now());
		res.put("message", "added note sucessfully");
		return messagesRepo.save(messages);
	}

	@Override
	public List<Messages> get10Messages(long loggedInUserId) {

		List<Messages> messages = messagesRepo.findTop10ByLoggedInIdOrderByCreatedDesc(loggedInUserId);

		return messages;
	}

	@Override
	public Map<String, String> deleteMessages(long id) {
		Map<String, String> res = new HashMap<>();
		if (messagesRepo.existsById(id)) {
			messagesRepo.deleteById(id);
			res.put("message", "deleted");
			return res;
		} else {
			res.put("message", "not");
			return res;
		}

	}

	@Override
	@Scheduled(cron = "0 0 * * * *")
	public void deleteOldMessages() {
		List<Long> distinctLoggedInIds = messagesRepo.findAllDistinctLoggedInId();
		System.out.println(distinctLoggedInIds);
		for (long loggedInId : distinctLoggedInIds) {
			List<Messages> messages = messagesRepo.findByLoggedInId(loggedInId);
			List<Messages> messagesToDelete = messagesRepo.findTop10ByLoggedInIdOrderByCreatedDesc(loggedInId);
			System.out.println("top10" + messagesToDelete);
			System.out.println("all" + messages);
			Set<Long> messageIdsToDelete = messagesToDelete.stream().map(Messages::getId).collect(Collectors.toSet());

			for (Messages message : messages) {
				if (!messageIdsToDelete.contains(message.getId())) {
					messagesRepo.delete(message);
				}
			}
		}
	}
}
