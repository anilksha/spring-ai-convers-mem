package com.example.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

	private final ChatClient chatClient;
	private final ChatMemory chatMemory;
	public ChatService(ChatClient.Builder chatClient, ChatMemory chatMemory) {
		super();
		this.chatClient = chatClient.defaultAdvisors(MessageChatMemoryAdvisor
				.builder(chatMemory).build()).build();
		this.chatMemory = chatMemory;
	}
	
	public String chat(String conversationId, String userMessage) {
		//MessageChatMemoryAdvisor advisor = MessageChatMemoryAdvisor.builder(chatMemory);
		return chatClient.prompt()
				.advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
				.user(userMessage)
				.call()
				.content();

	}

	
}
