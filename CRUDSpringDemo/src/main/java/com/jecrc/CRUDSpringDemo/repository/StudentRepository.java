package com.jecrc.CRUDSpringDemo.repository;

import com.jecrc.CRUDSpringDemo.entity.Student;
import com.jecrc.CRUDSpringDemo.service.StudentService;
import org.springframework.stereotype.Component;

@Component
public class StudentRepository {

   public Student saveStudent(Student student) {
       System.out.println("Inside Student Repository");
       System.out.println("Exit From Student Repository");
//       System.out.println(student.getName());
//       return null;

       Student s1 = new Student();
       s1.setName("Naman");
       s1.setEmail("naman@gmail.com");
       s1.setSubject("PCM");
       s1.setRollNo(105);
       s1.setAge(22);

       return s1;
   }
}
