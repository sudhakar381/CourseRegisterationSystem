package com.example.CourseRegistrationSystem.Controller;

import com.example.CourseRegistrationSystem.Model.Course;
import com.example.CourseRegistrationSystem.Model.Registerstudentdetails;
import com.example.CourseRegistrationSystem.Service.Courseservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("http://localhost:5500")
public class Coursecontroller {
    @Autowired
    Courseservice courseservice;

    @GetMapping("/courses")
    public List<Course> getcourses(){
        return courseservice.getcourses();
    }

    @GetMapping("admin/studentdetails")
    public List<Registerstudentdetails> getstudents(){

        return courseservice.getstudents();
    }

    @PostMapping("//registerstudent")
    public String registerstudent(@RequestParam String name,@RequestParam String mailid,@RequestParam String coursename){
         courseservice.registerstudent(name,mailid,coursename);
        return "Conguralation "+name+ " succesfull Register " +coursename;
    }

    @GetMapping("/homepage")
    public String home() {
        return "wellcome homepage";
    }
}
