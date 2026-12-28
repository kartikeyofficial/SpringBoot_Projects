package com.hibernateFundamental.service;

import com.hibernateFundamental.entity.Student;
import com.hibernateFundamental.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;

    }
    @Transactional
    public void createStudent(Student student){
        studentRepository.save(student);

    }
    @Transactional
    public Student getStudent(Long id){
        return studentRepository.findById(id);
    }
    @Transactional
    public void updateStudent(Long id,Student student){
        Student studentResp = studentRepository.findById(id);
        if (studentResp == null){
            throw new RuntimeException("Record Not Found");
        }
        studentResp.setName(student.getName());
        studentResp.setGender(student.getGender());
        studentResp.setEmail(student.getEmail());
        studentResp.setAge(student.getAge());
    }
    @Transactional
    public void deleteStudent(Long id){
        Student student = studentRepository.findById(id);

        if (student == null){
            throw new RuntimeException("Student not Found");
        }
        studentRepository.remove(student);
    }

}
