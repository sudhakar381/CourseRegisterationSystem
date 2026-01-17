package com.example.CourseRegistrationSystem.Service;

import com.example.CourseRegistrationSystem.Model.Users;
import com.example.CourseRegistrationSystem.Repository.Userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class Userservice {
    @Autowired
    Userrepo userrepo;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
    public void add(@RequestBody Users user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userrepo.save(user);
    }
}
