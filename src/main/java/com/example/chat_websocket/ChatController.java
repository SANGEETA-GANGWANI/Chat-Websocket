package com.example.chat_websocket;




import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

	  @MessageMapping("/sendMessage")
	    @SendTo("/topic/messages")
	    public ChatMessage send(ChatMessage message) {
	        return message;
	    }
}

