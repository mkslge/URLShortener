package org.example.urlshortener.services;

import org.apache.coyote.Response;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.bson.Document;
import org.example.urlshortener.config.MongoDBSingleton;


@RestController
@RequestMapping("/api/urls")
public class RedirectService {
    private final UrlLookupService urlLookupService;
    MongoDBSingleton connection = MongoDBSingleton.getMongoDBConnection();
    private final int REDIRECT_NO_CACHE_STATUS_CODE = 302;


    public RedirectService(UrlLookupService urlLookupService) {
        this.urlLookupService = urlLookupService;
    }

    @Cacheable
    @GetMapping("/redirect/{shortened_url}")
    public ResponseEntity<Void> getUrl(@PathVariable String shortened_url) {
        long startTime = System.nanoTime(); // Capture the start time in nanoseconds




        //check if our database contains a link

        HttpHeaders headers = new HttpHeaders();
        String url = urlLookupService.lookupUrl(shortened_url);

        headers.add("Location", url);
        if(!url.equals(UrlLookupService.DEFAULT_URL)) {
            connection.incrementUrlClickCount(shortened_url);
        }




        long endTime = System.nanoTime(); // Capture the end time in nanoseconds

        long durationInNanos = endTime - startTime; // Calculate the duration in nanoseconds

// Convert to other units for readability if needed
        double durationInMillis = (double) durationInNanos / 1_000_000.0;
        double durationInSeconds = (double) durationInNanos / 1_000_000_000.0;

        System.out.println("Execution time in nanoseconds: " + durationInNanos);
        System.out.println("Execution time in milliseconds: " + durationInMillis);
        System.out.println("Execution time in seconds: " + durationInSeconds);

        return new ResponseEntity<>(headers, HttpStatus.FOUND);
    }
}
