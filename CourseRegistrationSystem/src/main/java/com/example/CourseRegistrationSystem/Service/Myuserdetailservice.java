package com.example.CourseRegistrationSystem.Service;

import com.example.CourseRegistrationSystem.Model.Userprinciple;
import com.example.CourseRegistrationSystem.Model.Users;
import com.example.CourseRegistrationSystem.Repository.Userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class Myuserdetailservice implements UserDetailsService {
    @Autowired
    Userrepo repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    Users user = repo.getByUsername(username);
     if(user==null){
         throw new UsernameNotFoundException("user not found");
     }
     return new Userprinciple(user);
    }
}
