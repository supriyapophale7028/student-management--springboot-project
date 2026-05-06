package com.itshala.studentmanagementproject3.controller;

import com.itshala.studentmanagementproject3.model.Student;
import com.itshala.studentmanagementproject3.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
    @Autowired
    StudentService studentService;

    @PostMapping("/students")
    public ResponseEntity<Student> addStudent(@RequestBody Student student){
       Student saveStudent= studentService.addStudent(student);
      return new ResponseEntity<>(saveStudent,HttpStatus.CREATED);

    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents(){
     List<Student> studentList= studentService.getAllStudents();
     return new ResponseEntity<>(studentList,HttpStatus.OK);

    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable("id") int id){
    Student student=studentService.getStudentById(id);
    return new ResponseEntity<>(student,HttpStatus.OK);
    }

    @PutMapping("/student")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student){
    studentService.updateStudent(student);
    return new ResponseEntity<>(student,HttpStatus.OK);
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable("id") int id){
    studentService.deleteStudenById(id);
    return new ResponseEntity<>( "Delete Sucessfully" ,HttpStatus.OK);
    }


}
