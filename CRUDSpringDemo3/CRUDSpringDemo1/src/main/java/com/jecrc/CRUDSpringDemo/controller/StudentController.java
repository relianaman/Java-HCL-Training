package com.jecrc.CRUDSpringDemo.controller;


import com.jecrc.CRUDSpringDemo.dto.CreateStudentResponseDto;
import com.jecrc.CRUDSpringDemo.entity.Student;
import com.jecrc.CRUDSpringDemo.service.StudentService;
import com.jecrc.CRUDSpringDemo.dto.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;
    public StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<CreateStudentResponseDto> createStudent(@RequestBody CreateStudentRequestDto studentRequestDto) {
//        Student createStudent =  studentService.createStudent(student);

        CreateStudentResponseDto response = studentService.createStudent(studentRequestDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    //    @GetMapping("get/1")
//    @GetMapping("get/{id}")
//    public ResponseEntity<Student> getStudent(@PathVariable long id) {
//        Student studentResp = studentService.getStudent(id);
//
//        if (studentResp == null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//        }
//        return ResponseEntity.ok(studentResp);
//    }
//
//    //GetAll
//    @GetMapping("getAll")
//    public ResponseEntity<List<Student>> getAllStudent()
//    {
//        List<Student> studentList = studentService.getAllStudent();
//        if (studentList == null) {
////            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//            return ResponseEntity.notFound().build();
//        }
//        return ResponseEntity.ok(studentList);
//    }


    // new get method
    @GetMapping("get/{id}")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@PathVariable long id) {
        CreateStudentResponseDto studentResp = studentService.getStudent(id);

        if (studentResp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(studentResp);
    }

    //GetAll
    @GetMapping("getAll")
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent()
    {
        List<CreateStudentResponseDto> studentList = studentService.getAllStudent();

        if (studentList == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);
    }




    //Update Student
    //old method
//    @PutMapping("/update/{id}")
//    public ResponseEntity<Student> updateStudent(@PathVariable long id,
//                                                 @RequestBody Student studentReq)
//    {
//        Student studentResp = studentService.updateStudent(id, studentReq);
//        if (studentResp == null) {
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
//        }
//        return ResponseEntity.ok(studentResp);
//    }

    //new update method
    @PutMapping("/update/{id}")
    public ResponseEntity<CreateStudentResponseDto> updateStudent(@PathVariable long id,
                                                 @RequestBody UpdateStudentRequestDto studentReq)
    {
        CreateStudentResponseDto studentResp = studentService.updateStudent(id, studentReq);
        if (studentResp == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(studentResp);
    }

    //Delete Student
    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id)
    {
        Boolean isDelete = studentService.deleteStudent(id);
        if(!isDelete)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");
    }

    //Delete Soft Student
    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id)
    {
        Boolean isDeleted = studentService.deleteStudentSoftly(id);

        if(!isDeleted)
        {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");
    }
}
