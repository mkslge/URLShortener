package org.example.urlshortener.services;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/urls/analyze/{shortened_url}")
public class AnalyticsService {
    @PostMapping("create")
    public void createUrl(@PathVariable String shortened_url) {



        //return ResponseEntity.status(HttpStatus.CREATED).body(shortenedUrl);
    }
}
