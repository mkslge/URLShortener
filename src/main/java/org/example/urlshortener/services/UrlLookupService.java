package org.example.urlshortener.services;
import org.apache.coyote.Response;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.bson.Document;
import org.example.urlshortener.config.MongoDBSingleton;


@Service
public class UrlLookupService {

    private CacheManager cacheManager;

    public UrlLookupService(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }


    public static String DEFAULT_URL = "https://www.google.com";
    private final static MongoDBSingleton connection = MongoDBSingleton.getMongoDBConnection();
    @Cacheable(value = "urls", key="#shortenedUrl")
    public String lookupUrl(String url) {
        var cache = cacheManager.getCache("urls");
        if(cache != null) {
            String cached = cache.get(url, String.class);
            if(cached != null) {
                return cached;
            }
        }

        Document document = connection.getKey("shortened_url", url);
        String longUrl = document != null ? document.getString("original_url") : DEFAULT_URL;
        if(cache != null) {
            cache.put(url, longUrl);
        }

        return longUrl;

    }
}
