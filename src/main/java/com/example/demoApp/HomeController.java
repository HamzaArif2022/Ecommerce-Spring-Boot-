package com.example.demoApp;

import com.example.demoApp.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
//    @Autowired field injection not recommended
    private  MessageService messageService;

//    Constructor Injection recomended
    public HomeController(MessageService messageService) {
        this.messageService = messageService;
    }
    // Setter Injection
//    @Autowired
//    public void setMessageService(MessageService messageService) {
//        this.messageService=messageService;
//    }

    @GetMapping("/")
//    @ResponseBody // this tel the function to return the response data not the page
    public String home() {
        System.out.println("home");
        return messageService.getMessage();
    }
    @GetMapping("/about")
    public String about() {
        System.out.println("about");
        return "about page ";
    }
}
