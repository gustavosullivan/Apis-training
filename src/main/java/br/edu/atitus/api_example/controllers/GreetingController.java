package br.edu.atitus.api_example.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.RequestToViewNameTranslator;

@RestController
@RequestMapping("/greeting")

public class GreetingController {
    private final RequestToViewNameTranslator viewNameTranslator;

    public GreetingController(RequestToViewNameTranslator viewNameTranslator) {
        this.viewNameTranslator = viewNameTranslator;
    }

    @GetMapping(value = {"","/", "namePatch"})
    public ResponseEntity<String> getGreeting(
            @RequestParam(required = false) String name,
            @PathVariable(required = false) String namePatch ) {

        String greeting = "Hello";
        if (name == null)
            name = namePatch != null ? namePatch : "world";
        return ResponseEntity.ok(greeting + " " + name + "!");
    }
}
