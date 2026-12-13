package com.jecrc.CRUDSpringDemo.service;

import com.jecrc.CRUDSpringDemo.dto.CreateStudentRequestDto;
import com.jecrc.CRUDSpringDemo.dto.CreateStudentResponseDto;
import com.jecrc.CRUDSpringDemo.dto.UpdateStudentRequestDto;
import com.jecrc.CRUDSpringDemo.dto.UpdateStudentResponseDto;
import com.jecrc.CRUDSpringDemo.entity.Student;
import com.jecrc.CRUDSpringDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
// @Component
public class StudentService {

    //1.Listen to an endpoint
    //2.Business Logic
    //3.Finally Interact with database
    //4.Response to Client
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }


    //change 1
    public CreateStudentResponseDto createStudent(CreateStudentRequestDto studentReqDto)
    {
//        studentReq.setDeleted(false);
        Student student = mapToEntity(studentReqDto);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        Student studentResp = studentRepository.save(student);
        return mapToDto(studentResp);
    }

    public CreateStudentResponseDto getStudent(long id)
    {
        // return studentRepository.getOne(id);
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedFalse(id);
        if(studentResp.isPresent()) {
            return mapToGetDto(studentResp.get());
        }
        return null;
    }

    //GetAll
    public List<CreateStudentResponseDto> getAllStudent()
    {
        List<Student> studentList = studentRepository.findAllByDeletedFalse();
        return mapToGetAllDto(studentList);
    }

    //Update Student
    public CreateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto studentReq) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedFalse(id);
        if (existingStudent.isEmpty()) {
            return null;
        }
        Student studentTosave = existingStudent.get();

        studentTosave.setName(studentReq.getName());
//        studentTosave.setEmail(studentReq.getEmail());
        studentTosave.setAge(studentReq.getAge());
        studentTosave.setRollNo(studentReq.getRollNo());
        studentTosave.setSubject(studentReq.getSubject());
        studentTosave.setSemester(studentReq.getSemester());
        studentTosave.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(studentTosave);

        return mapToUpdateDto(savedStudent);
    }

    public Boolean deleteStudent(long id)
    {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedFalse(id);

        if(existingStudent.isEmpty()) return false;

        Student student = existingStudent.get();
        student.setDeleted(true);
        studentRepository.save(student);
        return true;
    }

    /* Soft Delete */
    public Boolean deleteStudentSoftly(Long id){

        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedFalse(id);

        if(existingStudent.isEmpty()){
            return false;
        }

        Student student = existingStudent.get();
        student.setDeleted(true);
        studentRepository.save(student);
        return true;
    }


    private Student mapToEntity(CreateStudentRequestDto studentReqDto) {
        Student student = new Student();
        student.setAge(studentReqDto.getAge());
        student.setEmail(studentReqDto.getEmail());
        student.setName(studentReqDto.getName());
        student.setRollNo(studentReqDto.getRollNo());
        student.setSubject(studentReqDto.getSubject());
        student.setSemester(student.getSemester());
        student.setDeleted(false);

        return student;
    }

    private CreateStudentResponseDto mapToDto(Student student) {
        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setSemester(student.getSemester());
        responseDto.setMessage("Student Saved Successfully");
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;
    }

    private CreateStudentResponseDto mapToUpdateDto(Student student) {
        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setSemester(student.getSemester());
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());
        responseDto.setMessage("Student Updated Successfully");

        return responseDto;
    }


    private CreateStudentResponseDto mapToGetDto(Student student) {
        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setSemester(student.getSemester());
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());
        responseDto.setMessage("Student Details");

        return responseDto;
    }

    private List<CreateStudentResponseDto> mapToGetAllDto(List<Student> studentList) {

        List<CreateStudentResponseDto> responseList =
                new ArrayList<>();

        for (Student student : studentList) {
            responseList.add(mapToGetDto(student));
        }

        return responseList;
    }
}