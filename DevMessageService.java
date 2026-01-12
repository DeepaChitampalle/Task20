package com.example.springBootDemo.service;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class DevMessageService implements MessageService {
        @Override
        public String getMessage() {
            return "DEV is working";
        }
}


