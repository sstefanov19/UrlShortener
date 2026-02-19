package org.example.shorturlproject.controller;

import org.example.shorturlproject.dto.UrlShortenerRequest;
import org.example.shorturlproject.dto.UrlShortenerResponse;
import org.example.shorturlproject.service.UrlShortenerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1")
public class UrlShortenerController {

    private final UrlShortenerService urlShortenerService;

    public UrlShortenerController(UrlShortenerService urlShortenerService) {
        this.urlShortenerService = urlShortenerService;
    }

    @PostMapping("/urls")
    public ResponseEntity<UrlShortenerResponse> urlShortener(@RequestBody UrlShortenerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(urlShortenerService.urlShortener(request.long_url()));
    }


    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> getLongUrl(@PathVariable String shortCode) {
        String longUrl = urlShortenerService.getLongUrl(shortCode);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(longUrl))
                .build();
    }

}
