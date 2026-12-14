package com.JDBCDemo.service;

import com.JDBCDemo.model.Student;
import com.JDBCDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public void createStudent(Student student){
        studentRepository.createStudent(student);
    }
    public List<Student> getAll(){
       return studentRepository.getStudent();
    }
    public Student getStudentById(Long id){
        return studentRepository.getStudentById(id);
    }
    public Student updateStudent(Student student,Long id){
        return studentRepository.updateStudent(student,id);
    }
    public void deleteById(Long id){
        studentRepository.deleteStudent(id);
    }

}
