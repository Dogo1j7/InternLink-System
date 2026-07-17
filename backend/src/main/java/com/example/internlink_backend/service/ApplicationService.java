package com.example.internlink_backend.service;


import com.example.internlink_backend.entity.Application;
import com.example.internlink_backend.repository.ApplicationRepository;

import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ApplicationService {


    private final ApplicationRepository repository;


    public ApplicationService(ApplicationRepository repository) {

        this.repository = repository;

    }



    // STUDENT APPLY

    public Application apply(Application application) {

        application.setStatus("PENDING");

        return repository.save(application);

    }



    // GET ALL APPLICATIONS

    public List<Application> getAll() {

        return repository.findAll();

    }



    // COMPANY ACCEPT OR REJECT

    public Application updateStatus(Long id, String status) {


        Application application = repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Application not found")
                );


        application.setStatus(status);


        return repository.save(application);

    }



    // STUDENT VIEW APPLICATIONS

    public List<Application> getStudentApplications(String email) {


        return repository.findByStudentEmail(email);

    }



    // STUDENT CONFIRM OFFER

    public Application confirmApplication(Long id) {


        Application selected = repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Application not found")
                );


        selected.setStatus("CONFIRMED");


        repository.save(selected);



        List<Application> applications =
                repository.findByStudentEmail(
                        selected.getStudentEmail()
                );



        for (Application app : applications) {


            if (!app.getId().equals(id)
                    && "ACCEPTED".equals(app.getStatus())) {


                app.setStatus("CANCELLED");

                repository.save(app);

            }

        }


        return selected;

    }


}