package org.example.parser.controller;

import org.example.parser.service.ParseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class ParseController {

    private final ParseService parseService;

    public ParseController(ParseService parseService) {
        this.parseService = parseService;
    }

    @GetMapping("/parse")
    public String parse() throws IOException {
        return parseService.parse();
    }
}
