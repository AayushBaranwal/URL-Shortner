package com.urlshortener.controller;

import com.urlshortener.dto.UrlRequest;
import com.urlshortener.entity.Url;
import com.urlshortener.service.UrlService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class UrlController {

    @Autowired
    private UrlService service;

    // Shorten URL
    @PostMapping("/shorten")
public Url shorten(@RequestBody UrlRequest request) {
    return service.shortenUrl(request.getLongUrl());
}
    // Redirect
    @GetMapping("/{code}")
public ResponseEntity<Void> redirect(@PathVariable String code) {
    String url = service.getOriginalUrl(code);

    return ResponseEntity.status(302)
            .header("Location", url)
            .build();
}
}