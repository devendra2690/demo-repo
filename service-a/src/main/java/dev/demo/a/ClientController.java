package dev.demo.a;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
public class ClientController {

    private static final Logger log = LoggerFactory.getLogger(ClientController.class);
    private final RestTemplate restTemplate;

    @Value("${demo.service-b.base-url:http://localhost:8082}")
    private String serviceBBaseUrl;

    public ClientController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/call-b")
    public Map callServiceB() {
        String url = serviceBBaseUrl + "/whoami";
        log.info("Calling Service B at {}", url);
        Map resp = restTemplate.getForObject(url, Map.class);
        log.info("Received from B: {}", resp);
        return resp;
    }
}
