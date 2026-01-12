package com.example.springBootDemo.controller;
import com.example.springBootDemo.service.MessageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
        private final MessageService messageService;
        public Controller(MessageService messageService) {
            this.messageService = messageService;
        }

        @GetMapping("/message")
        public String getMessage() {
            return messageService.getMessage();
        }

}


