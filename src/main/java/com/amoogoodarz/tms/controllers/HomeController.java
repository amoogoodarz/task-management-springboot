package com.amoogoodarz.tms.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller("/")
public class HomeController {

    @GetMapping
    public ResponseEntity<String> index() {
        return ResponseEntity.ok("index");
    }
}
