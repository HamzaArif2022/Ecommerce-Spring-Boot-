package com.example.demoApp;

import org.springframework.stereotype.Service;


@Service
public class MessageService {
    public String getMessage(){
        return "hello from a service injected ";
    }
}
