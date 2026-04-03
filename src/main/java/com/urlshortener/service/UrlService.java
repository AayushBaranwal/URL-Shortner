package com.urlshortener.service;

import com.urlshortener.entity.Url;
import com.urlshortener.repository.UrlRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repo;

    // Generate short code
    public String generateShortCode() {
        String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }

        return sb.toString();
    }

    // Save URL
    public Url shortenUrl(String longUrl) {
        Url url = new Url();
        url.setLongUrl(longUrl);
        url.setShortCode(generateShortCode());
        return repo.save(url);
    }

    // Get original URL
    public String getOriginalUrl(String code) {
        return repo.findByShortCode(code)
                .map(Url::getLongUrl)
                .orElse("URL not found");
    }
}