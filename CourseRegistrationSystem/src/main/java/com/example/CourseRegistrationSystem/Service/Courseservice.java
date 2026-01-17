package com.example.CourseRegistrationSystem.Service;

import com.example.CourseRegistrationSystem.Model.Course;
import com.example.CourseRegistrationSystem.Model.Registerstudentdetails;
import com.example.CourseRegistrationSystem.Repository.Courserepository;
import com.example.CourseRegistrationSystem.Repository.Registerstudentdetailsrepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@org.springframework.stereotype.Service
public class Courseservice {
    @Autowired
    Courserepository courserepository;
    @Autowired
    Registerstudentdetailsrepository registerstudentdetailsrepository;
    public List<Course> getcourses() {
        return courserepository.findAll();
    }
    public List<Registerstudentdetails> getstudents(){
        return registerstudentdetailsrepository.findAll();
    }


    public void registerstudent(String name, String mailid, String coursename) {
        Registerstudentdetails r = new Registerstudentdetails(name,mailid,coursename);
        registerstudentdetailsrepository.save(r);
    }
}
