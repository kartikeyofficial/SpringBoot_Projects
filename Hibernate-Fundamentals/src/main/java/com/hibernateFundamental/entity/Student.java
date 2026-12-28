package com.hibernateFundamental.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="student_id")
    private long id;
    @Column(name="student_name",
    nullable = false)
    private String name;
    @Enumerated(EnumType.STRING)
    @Column(name = "student_gender",
    nullable = false)
    private StudentGender gender;
    @Column(name="student_email",
    nullable = false)
    private String email;
    @Column(name="student_age",
    nullable = false)
    private int age;
    @Embedded
    @Column(name = "Student_address",
    nullable = false)
    private Address address;

    public Student(){

    }

    public Student(String name, StudentGender gender, String email, int age, Address address) {
        this.name = name;
        this.gender = gender;
        this.email = email;
        this.age = age;
        this.address = address;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public StudentGender getGender() {
        return gender;
    }

    public void setGender(StudentGender gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
