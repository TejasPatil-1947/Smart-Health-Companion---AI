package com.Tracker.Controller;

import com.Tracker.Services.Impl.GeminiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gemini")
public class GeminiController {

    @Autowired
    private GeminiService geminiService;


    @GetMapping("/ask/{userId}")
    public String askGeminiApi(@PathVariable Long userId){
        return geminiService.askGemini(userId);
    }
}
