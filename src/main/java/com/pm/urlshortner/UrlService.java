package com.pm.urlshortner;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class UrlService {
    private final UrlRepo urlRepo;
    SecureRandom random = new SecureRandom();
    private static final String letters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789_";

    public URLObject createUrlById(String id,String url){
        if(urlRepo.existsById(id)){
            URLObject urlObject = urlRepo.findById(id).get();
            Instant time = urlObject.getTimestamp();
            if(!Instant.now().isAfter(time.plus(Duration.ofDays(7)))){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Short URL already exists");
            }else{
                urlObject.setTimestamp(Instant.now());
                urlObject.setUrl(url);
                urlRepo.save(urlObject);
            }
            return urlObject;
        }else {
            URLObject urlObject = URLObject.builder()
                    .id(id)
                    .url(url)
                    .timestamp(Instant.now())
                    .build();
            urlRepo.save(urlObject);
            // urlRepo.save(new URLObject(id, url, Instant.now()));
            return urlObject;
        }
    }

    public URLObject createUrl(String url){
        StringBuilder id ;
        do{
            id = new StringBuilder();
            for(int i=0;i<6;i++){
                int rand = random.nextInt(62);
                id.append(letters.charAt(rand));
            }
        }while(urlRepo.existsById(id.toString()));

        URLObject urlObject = URLObject.builder()
                .url(url)
                .id(id.toString())
                .timestamp(Instant.now())
                .build();
        urlRepo.save(urlObject);
        return urlObject;
    }

    public String getUrlById(String id){
        if(urlRepo.existsById(id)){
            URLObject urlObject = urlRepo.findById(id).get();
            if(!urlObject.getTimestamp().plus(Duration.ofDays(7)).isBefore(Instant.now()))
                return urlObject.getUrl();
            else{
                urlRepo.deleteById(id);
                return null;
            }
        }
        return null;
    }
}
