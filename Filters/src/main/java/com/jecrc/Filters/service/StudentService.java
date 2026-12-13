package com.jecrc.Filters.service;

import com.jecrc.Filters.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    public void createStudent(Student student) {
        System.out.println("Student Created");
        System.out.println("Name: " + student.getName());
        System.out.println("Email" + student.getEmail());
    }
}
