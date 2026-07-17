package com.example.internlink_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "applications")
public class Application {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String studentName;


    private String studentEmail;


    private Long internshipId;


    private String status;


    public Application() {
    }


    public Application(String studentName,
                       String studentEmail,
                       Long internshipId,
                       String status) {

        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.internshipId = internshipId;
        this.status = status;

    }


    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getStudentName() {
        return studentName;
    }


    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }


    public String getStudentEmail() {
        return studentEmail;
    }


    public void setStudentEmail(String studentEmail) {
        this.studentEmail = studentEmail;
    }


    public Long getInternshipId() {
        return internshipId;
    }


    public void setInternshipId(Long internshipId) {
        this.internshipId = internshipId;
    }


    public String getStatus() {
        return status;
    }


    public void setStatus(String status) {
        this.status = status;
    }

}