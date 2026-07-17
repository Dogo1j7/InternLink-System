package com.example.internlink_backend.controller;


import com.example.internlink_backend.entity.Application;
import com.example.internlink_backend.service.ApplicationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {


    private final ApplicationService service;


    public ApplicationController(ApplicationService service) {

        this.service = service;

    }


    // Student apply internship
    @PostMapping
    public ResponseEntity<Application> apply(
            @RequestBody Application application) {


        return ResponseEntity.ok(
                service.apply(application)
        );

    }



    // Get all applications
    @GetMapping
    public ResponseEntity<List<Application>> getAll() {


        return ResponseEntity.ok(
                service.getAll()
        );

    }



    // Company accept or reject application
    @PutMapping("/{id}")
    public ResponseEntity<Application> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {


        return ResponseEntity.ok(
                service.updateStatus(id, status)
        );

    }



    // Student view his/her applications
    @GetMapping("/student/{email}")
    public ResponseEntity<List<Application>> getStudentApplications(
            @PathVariable String email) {


        return ResponseEntity.ok(
                service.getStudentApplications(email)
        );

    }



    // Student confirm one accepted internship
    @PutMapping("/confirm/{id}")
    public ResponseEntity<Application> confirmApplication(
            @PathVariable Long id) {


        return ResponseEntity.ok(
                service.confirmApplication(id)
        );

    }


}