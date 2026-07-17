package com.example.internlink_backend.repository;

import com.example.internlink_backend.entity.Internship;
import org.springframework.data.jpa.repository.JpaRepository;


public interface InternshipRepository 
        extends JpaRepository<Internship, Long> {

}
