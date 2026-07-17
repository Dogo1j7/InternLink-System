package com.example.internlink_backend.controller;


import com.example.internlink_backend.entity.Internship;
import com.example.internlink_backend.service.InternshipService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;



@RestController
@RequestMapping("/api/internships")
@CrossOrigin(origins = "*")
public class InternshipController {


    private final InternshipService service;


    public InternshipController(InternshipService service){

        this.service = service;

    }



    // CREATE
    @PostMapping
    public ResponseEntity<Internship> create(
            @RequestBody Internship internship){

        return ResponseEntity.ok(
                service.create(internship)
        );

    }



    // READ
    @GetMapping
    public ResponseEntity<List<Internship>> getAll(){

        return ResponseEntity.ok(
                service.getAll()
        );

    }



    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Internship> update(
            @PathVariable Long id,
            @RequestBody Internship internship){

        return ResponseEntity.ok(
                service.update(id, internship)
        );

    }



    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id){

        service.delete(id);

        return ResponseEntity.ok(
                "Internship deleted"
        );

    }

}