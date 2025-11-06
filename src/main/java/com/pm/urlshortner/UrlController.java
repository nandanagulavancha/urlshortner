package com.pm.urlshortner;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UrlController {
    private final UrlService urlService;

    @GetMapping("/")
    public String home() {
        return "index.html";
    }

    @PostMapping("/create")
    @ResponseBody
    public URLObject createUrl(@RequestParam String url, @RequestParam(required = false) String id) {
        if (id == null) {
            return urlService.createUrl(url);
        } else {
            return urlService.createUrlById(id, url);
        }
    }

    @GetMapping("/{id:[^\\.]+}")
    public String redirectUrl(@PathVariable String id) {
        String url = urlService.getUrlById(id);
        System.out.println(url);
        if (url == null) {
            // throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Short URL not found");
            return "redirect:" + "/?id=" + id;
        } else {
            return "redirect:" + url;
        }
    }
}
