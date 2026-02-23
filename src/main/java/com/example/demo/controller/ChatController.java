package com.example.demo.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.ChatService;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

	private final ChatService srvc;

	public ChatController(ChatService srvc) {
		super();
		this.srvc = srvc;
	}

	
	@PostMapping("/{conversationId}")
	public String chat(@PathVariable String conversationId,
			@RequestBody String message) {
		
		return srvc.chat(conversationId, message);
	}
}
