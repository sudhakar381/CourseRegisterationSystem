package com.example.CourseRegistrationSystem.Repository;

import com.example.CourseRegistrationSystem.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Userrepo extends JpaRepository<Users,Integer> {
    Users getByUsername(String username);
}
