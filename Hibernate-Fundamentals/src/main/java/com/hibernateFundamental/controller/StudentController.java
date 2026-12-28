package com.hibernateFundamental.controller;

import com.hibernateFundamental.entity.Student;
import com.hibernateFundamental.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student){
       studentService.createStudent(student);
        return ResponseEntity.ok("Student Record Created Successfully");
    }
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){
        Student response = studentService.getStudent(id);
        return ResponseEntity.ok(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@PathVariable Long id,@RequestBody Student student){
        studentService.updateStudent(id,student);
        return ResponseEntity.ok("Record Updated Successfully");
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student Record Deleted Successfully");
    }
}
