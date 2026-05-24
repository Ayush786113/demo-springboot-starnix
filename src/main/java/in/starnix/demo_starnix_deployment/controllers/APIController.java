package in.starnix.demo_starnix_deployment.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class APIController {
    @GetMapping
    public ResponseEntity<Map<String, String>> home() {
        Map<String, String> map = new HashMap<>();
        map.put("Hello", "World");
        return new ResponseEntity<>(map, HttpStatus.OK);
    }
}
