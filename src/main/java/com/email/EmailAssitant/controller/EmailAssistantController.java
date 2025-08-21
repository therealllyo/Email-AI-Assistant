package com.email.EmailAssitant.controller;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.email.EmailAssitant.dto.EmailRequest;
import com.email.EmailAssitant.service.EmailAssistantService;
@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
@CrossOrigin(origins = "*")
public class EmailAssistantController {
	
	private final EmailAssistantService emailAssistantService;
	public EmailAssistantController(EmailAssistantService emailAssistantService) {
        this.emailAssistantService = emailAssistantService; 
    }
	
	
    @PostMapping("/generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest emailRequest) {
        String response = emailAssistantService.generateEmailReply(emailRequest);
        return ResponseEntity.ok(response);
}
}
