package com.example.internlink_backend.service;


import com.example.internlink_backend.entity.Internship;
import com.example.internlink_backend.repository.InternshipRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class InternshipService {


    private final InternshipRepository repository;


    public InternshipService(InternshipRepository repository){

        this.repository = repository;

    }



    // CREATE
    public Internship create(Internship internship){

        return repository.save(internship);

    }



    // READ
    public List<Internship> getAll(){

        return repository.findAll();

    }



    // UPDATE
    public Internship update(Long id, Internship data){

        Internship internship = repository.findById(id)
                .orElseThrow(
                    () -> new RuntimeException("Internship not found")
                );


        internship.setTitle(data.getTitle());
        internship.setDescription(data.getDescription());
        internship.setCompanyName(data.getCompanyName());
        internship.setLocation(data.getLocation());
        internship.setDuration(data.getDuration());


        return repository.save(internship);

    }



    // DELETE
    public void delete(Long id){

        repository.deleteById(id);

    }

}