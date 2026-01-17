package com.example.CourseRegistrationSystem.Repository;

import com.example.CourseRegistrationSystem.Model.Registerstudentdetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Registerstudentdetailsrepository extends JpaRepository<Registerstudentdetails,Integer> {
}
