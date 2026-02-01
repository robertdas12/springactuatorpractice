package com.example.actuator.springactuatorpractice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.actuator.springactuatorpractice.entities.Student;
import com.example.actuator.springactuatorpractice.repository.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService{


      private final StudentRepo studentRepo;

       
    public StudentServiceImpl(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }




    @Override
    public Student addStudent(Student student) {
         if (student==null) {
             return null;
         }
         else{
             return this.studentRepo.save(student);
         }
    }




    @Override
    public List<Student> getAllStudent() {
       return this.studentRepo.findAll();
    }

}
