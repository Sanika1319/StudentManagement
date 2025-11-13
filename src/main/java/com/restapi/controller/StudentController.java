package com.restapi.controller;
import java.util.List;
import java.util.Optional;

import com.restapi.Entity.Student;
import com.restapi.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {
    @Autowired
    StudentRepository repository;

//    get all the students
    @GetMapping("/students")
    public List<Student> getAllStudents(){
        List<Student> students = repository.findAll();
        return students;
    }
    @GetMapping("/students/{id}")
    public Optional<Student> getStudent(@PathVariable int id){
        Optional<Student> student = repository.findById(id);

        return student;
    }

    @PostMapping("/student/add")
    @ResponseStatus(code = HttpStatus.CREATED)
    public void createStudent(@RequestBody Student student){
        repository.save(student);

    }
    @PutMapping("/student/update/{id}")
    public Student updateStudents(@PathVariable int id){
       Student student = repository.findById(id).get();
       student.setName("Rutuja");
       student.setPercentage(95);
       repository.save(student);
       return student;
    }
    @DeleteMapping("/student/delete/{id}")
    public void removeStudent(@PathVariable int id){
        Student student = repository.findById(id).get();
        repository.delete(student);
    }
}
