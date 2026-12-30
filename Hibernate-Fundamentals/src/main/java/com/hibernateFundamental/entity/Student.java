package com.hibernateFundamental.entity;

import jakarta.persistence.*;

import java.util.Set;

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

    @ElementCollection
    @CollectionTable(
            name = "student_Address",
            joinColumns = @JoinColumn(name = "student_id")
    )
    private Set<Address> addresses;

    @ElementCollection
    @CollectionTable(
            name = "student_skills",
            joinColumns = @JoinColumn(name = "student_id")
    )
    private Set<String> skills;



//    @Embedded
//    @AttributeOverrides({
//            @AttributeOverride(
//                    name = "houseNo",
//                    column = @Column(name = "current_houseNo")
//            ),
//            @AttributeOverride(
//                    name = "street",
//                    column = @Column(name = "current_street")
//            ),
//            @AttributeOverride(
//                    name = "city",
//                    column = @Column(name = "current_city")
//            ),
//            @AttributeOverride(
//                    name = "state",
//                    column = @Column(name = "current_state")
//            ),
//            @AttributeOverride(
//                    name = "pinCode",
//                    column = @Column(name = "current_pinCode")
//            )
//    })
//    private Address currentAddress;
//    @Embedded
//    @AttributeOverrides({
//            @AttributeOverride(
//                    name = "houseNo",
//                    column = @Column(name = "permanent_houseNo")
//            ),
//            @AttributeOverride(
//                    name = "street",
//                    column = @Column(name = "permanent_street")
//            ),
//            @AttributeOverride(
//                    name = "city",
//                    column = @Column(name = "permanent_city")
//            ),
//            @AttributeOverride(
//                    name = "state",
//                    column = @Column(name = "permanent_state")
//            ),
//            @AttributeOverride(
//                    name = "pinCode",
//                    column = @Column(name = "permanent_pinCode")
//            )
//    })
//    private Address permanentAddress;

    public Student(){}

    public Student(long id, String name, StudentGender gender, String email, int age, Set<Address> addresses, Set<String> skills) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.email = email;
        this.age = age;
        this.addresses = addresses;
        this.skills = skills;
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

    public Set<Address> getAddresses() {
        return addresses;
    }

    public void setAddresses(Set<Address> addresses) {
        this.addresses = addresses;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public void setSkills(Set<String> skills) {
        this.skills = skills;
    }
}
