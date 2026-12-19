package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
@EqualsAndHashCode
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    //private List<Course> registeredCourses;
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

//    public Student(String studentId, String studentName, Gender gender, Address address, Department department, List<Course> registeredCourses) {
//        this.studentId = String.format("S%06d", nextId++);
//        this.studentName = studentName;
//        this.gender = gender;
//        this.address = address;
//        this.department = department;
//        //this.registeredCourses = new ArrayList<>();
//    }
}
