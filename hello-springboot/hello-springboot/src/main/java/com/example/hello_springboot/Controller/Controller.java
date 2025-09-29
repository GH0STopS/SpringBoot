package com.example.hello_springboot.Controller;

import com.example.hello_springboot.DTOS.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class Controller {

    @GetMapping("/bye/{bye}")
    public ResponseEntity<String> response(@PathVariable String bye){
        return ResponseEntity.status(200).body(bye);
    }

    @PostMapping("/json")
    public ResponseEntity<String> response(@RequestBody Employee a){
        return ResponseEntity.status(200).body(a.name);
    }
}
