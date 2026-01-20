package demo.javatechie.genai.sptringai.controller;

import demo.javatechie.genai.sptringai.service.SpringAiSvc;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("springai/chat")
public class SpringAiController {
    private final SpringAiSvc service;
    public SpringAiController(SpringAiSvc service) {
        this.service=service;
    }
    @GetMapping("/openai")
    ResponseEntity<String> getChatResponse(@RequestParam String message) {
        return ResponseEntity.ok().body(service.openAiLLM(message));
    }
}
