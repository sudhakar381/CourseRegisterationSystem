package com.example.CourseRegistrationSystem.Controller;

import com.example.CourseRegistrationSystem.Model.Users;
import com.example.CourseRegistrationSystem.Service.Userservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Usercotroller {
    @Autowired
    Userservice userservice;


//    @GetMapping("/public")
//    public String homepage(){
//        return "Welcome Home Page";
//    }
//
//    @GetMapping("/user")
//    public String userpage(){
//        return "Welcome User Page";
//    }
//
//
//    @GetMapping("/home")
//    public String page(){
//        return "Welcome our Page";
//    }
//
    @GetMapping("/admin")
    public String adminpage(){
        return "Welcome admin Page";
    }


    @PostMapping("/admin/add")
   public String add(@RequestBody Users user){
        userservice.add(user);
        return "scuessfull";
    }
}
