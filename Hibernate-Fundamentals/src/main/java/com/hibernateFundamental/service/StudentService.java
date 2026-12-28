package com.hibernateFundamental.service;

import com.hibernateFundamental.entity.Student;
import com.hibernateFundamental.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;

    }
    public Student createStudent(Student student){

      return null;
    }
    public Student getStudent(Long id){
        return null;
    }
    public Student updateStudent(Long id,Student student){
        return null;
    }
    public void deleteStudent(Long id){

    }

}
