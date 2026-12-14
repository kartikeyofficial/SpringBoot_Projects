package com.JDBCDemo;

import com.JDBCDemo.model.Student;
import com.JDBCDemo.repository.StudentRepository;

public class Main {
    public static void main(String[] args) {

        StudentRepository studentRepository = new StudentRepository();

        //studentRepository.createStudent(new Student("Rohan", "rohan@gmail.com", 21));

       //studentRepository.updateStudent(
                //new Student("Kumar Kartikey", "kumarkartikey10@gmail.com", 22), 2L);

        studentRepository.deleteStudent(1L);

       studentRepository.getStudent();

    }
}
