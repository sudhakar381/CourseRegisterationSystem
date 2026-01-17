package com.example.CourseRegistrationSystem.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Registerstudentdetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-generate ID in MySQL
    private int id;


    private String name;
    private String mailid;
    private String coursename;
    public Registerstudentdetails(String name, String mailid, String coursename) {
        this.name = name;
        this.mailid = mailid;
        this.coursename = coursename;
    }

}
