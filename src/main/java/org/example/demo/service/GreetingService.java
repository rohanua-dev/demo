package org.example.demo.service;

//import org.example.demo.dto.GreetingDto;
//import org.example.demo.dto.Response;
//import org.example.demo.entity.Greetings;
//import org.example.demo.repository.GreetingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

@Service
public class GreetingService {

//    @Autowired
//    private GreetingRepository greetingRepository;

//    ObjectMapper objectMapper = new ObjectMapper();
//
//    public ResponseEntity<Response> save(GreetingDto greetingDto) {
//        Greetings greetings = objectMapper.convertValue(greetingDto, Greetings.class);
//        Greetings greetings1 = greetingRepository.save(greetings);
//        return greetings1 == null ? new ResponseEntity<>(new Response("There was an error while persisting the data"), HttpStatus.INTERNAL_SERVER_ERROR) : new ResponseEntity<>(new Response("Successfully persisted the data"), HttpStatus.OK) ;
//    }
//
//    public ResponseEntity<List<GreetingDto>> getAll() {
//        List<GreetingDto> response = new ArrayList<>();
//        List<Greetings> greetings = greetingRepository.findAll();
//        for (Greetings greeting : greetings) {
//            GreetingDto greetingDto = objectMapper.convertValue(greeting, GreetingDto.class);
//            response.add(greetingDto);
//        }
//        return new ResponseEntity<>(response, HttpStatus.OK);
//    }


    public String resposeToTharun() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Greeting</title>
            </head>
            <body style="text-align:center; padding:50px;">

                <h1>HI Mr. NARASIMHA VARHAYA SAI THARUN KUMAR SEEKALLU RAMESH</h1>

                <div style="max-width:350px; margin:20px auto;">
                    <div class="tenor-gif-embed"
                         data-postid="11262430141514783192"
                         data-share-method="host"
                         data-aspect-ratio="1"
                         data-width="100%">
                    </div>
                </div>

                <script async src="https://tenor.com/embed.js"></script>

            </body>
            </html>
            """;
    }
}
