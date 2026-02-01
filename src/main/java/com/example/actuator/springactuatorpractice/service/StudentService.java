package com.example.actuator.springactuatorpractice.service;

import java.util.List;

import com.example.actuator.springactuatorpractice.entities.Student;

public interface StudentService {

     public Student addStudent(Student student);
     public List<Student> getAllStudent();
}
