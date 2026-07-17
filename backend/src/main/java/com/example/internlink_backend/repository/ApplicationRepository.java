package com.example.internlink_backend.repository;


import com.example.internlink_backend.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ApplicationRepository extends JpaRepository<Application, Long> {


    List<Application> findByStudentEmail(String studentEmail);


}