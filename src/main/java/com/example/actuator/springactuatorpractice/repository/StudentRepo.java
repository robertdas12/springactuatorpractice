package com.example.actuator.springactuatorpractice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.actuator.springactuatorpractice.entities.Student;

public interface StudentRepo  extends JpaRepository<Student,Integer>{

}
