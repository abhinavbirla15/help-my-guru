package com.myproject.helpmyguru.controller;

import com.myproject.helpmyguru.dto.userRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/activity")
public class activityRequestController {

    @GetMapping("/request")
    public ResponseEntity<String> activityRequest(@RequestBody userRequestDto userRequestDto) {

        // Handle the activity request here

        return ResponseEntity.ok("Activity request recieved successfully");
    }
    
}
