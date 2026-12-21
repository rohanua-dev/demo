package org.example.demo.controller;

//import org.example.demo.dto.GreetingDto;
//import org.example.demo.dto.Response;
//import org.example.demo.entity.Greetings;
import org.example.demo.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("/greeting")
public class GreetingsController {

    @Autowired
    private GreetingService greetingService;
//
//    @PutMapping("/greet")
//    public ResponseEntity<Response> save(@RequestBody GreetingDto greetingDto) {
//        return greetingService.save(greetingDto);
//    }
//
//    @GetMapping("/greetings")
//    public ResponseEntity<List<GreetingDto>> getAll() {
//        return greetingService.getAll();
//    }

    @GetMapping("/tharun")
    public String responseToTharun() {
        return greetingService.resposeToTharun();
    }
}
