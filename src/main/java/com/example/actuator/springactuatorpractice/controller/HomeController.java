package com.example.actuator.springactuatorpractice.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.actuator.springactuatorpractice.entities.Student;
import com.example.actuator.springactuatorpractice.service.StudentService;

@RestController
@RequestMapping("/home")
public class HomeController {

     private final StudentService studentService;

     public HomeController(StudentService studentService) {
      this.studentService = studentService;
   }


    @GetMapping("/test")
    public String test(){
      return "hello from test, welcome to springboot actuator practice";
    }

     @PostMapping("/add")
     public Student addStudent(@RequestBody Student student){
           return this.studentService.addStudent(student);
     }


      @GetMapping("/getAll")
     public List<Student> getAllStudent(){
       return  this.studentService.getAllStudent();
     }
}
