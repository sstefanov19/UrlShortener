package org.example.shorturlproject.service;

import org.example.shorturlproject.dto.LongUrlProjection;
import org.example.shorturlproject.dto.UrlShortenerResponse;
import org.example.shorturlproject.model.Url;
import org.example.shorturlproject.repository.UrlShortenerRepository;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;

@Service
public class UrlShortenerService {

    private static final String ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

    private final UrlShortenerRepository urlShortenerRepository;

    public UrlShortenerService(UrlShortenerRepository urlShortenerRepository) {
        this.urlShortenerRepository = urlShortenerRepository;
    }


    public UrlShortenerResponse urlShortener(String long_url) {

        String hashedUrl  = hash(long_url);
        for(int i = 0; i < hashedUrl.length() - 6; i++) {
            String slice = hashedUrl.substring(i, i + 6);
            String shortCode = encode(Long.parseLong(slice, 16));
            if(!urlShortenerRepository.existsByShortCode(shortCode)) {
                urlShortenerRepository.save(new Url(
                        shortCode,
                        long_url,
                        LocalDateTime.now()
                ));
                return new UrlShortenerResponse("stefans.urls/" +shortCode);
            }
        }
        throw  new RuntimeException("Couldn't generate short url");
    }


    @Cacheable(key = "#shortCode" , value = "urls")
    public String getLongUrl(String shortCode) {
        return urlShortenerRepository.findByShortCode(shortCode)
                .map(LongUrlProjection::getLongUrl)
                .orElseThrow(() -> new RuntimeException("Short URL not found"));
    }


    private String hash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes());
            StringBuilder hexString = new StringBuilder();
            for(byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if(hex.length() == 1) {
                    hexString.append("0");
                }
                hexString.append(hex);
            }
            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    private static String encode(long num) {
        StringBuilder sb = new StringBuilder();
        while(num > 0) {
            sb.append(ALPHABET.charAt((int)(num % 62)));
            num /= 62;
        }
        return sb.reverse().toString();
    }


    private static long decode(String str) {
        long num = 0;
        for(char c:  str.toCharArray()) {
            num = num * 62 + ALPHABET.indexOf(c);
        }
        return num;
    }


}
