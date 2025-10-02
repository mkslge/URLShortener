package org.example.urlshortener;

import org.example.urlshortener.services.UrlLookupService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
class UrlShortenerApplicationTests {

    @Autowired
    private UrlLookupService urlLookupService;

    @Test
    void testRedisCache() {
        String key = "dEVG62";

        // first call: should hit MongoDB (simulate DB fetch)
        String first = urlLookupService.lookupUrl(key);

        // second call: should come from cache
        String second = urlLookupService.lookupUrl(key);

        // check they are equal
        assertThat(second).isEqualTo(first);

        // if you print something in lookupUrl(), you should see that MongoDB fetch happens only once
        System.out.println("First call: " + first);
        System.out.println("Second call: " + second);

    }

}
