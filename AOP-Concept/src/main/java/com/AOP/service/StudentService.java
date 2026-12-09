package com.AOP.service;

import com.AOP.annotation.TrackExecutionTime;
import com.AOP.entity.Student;
import com.AOP.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
   private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq){
        System.out.println("Student Saved");
        Student studentResp = studentRepository.save(studentReq);

        return studentResp;
    }
    @TrackExecutionTime
    public List<Student> getAllStudent(){
        List<Student> studentList = studentRepository.findAll();

        return studentList;
    }
}
