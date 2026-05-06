package com.itshala.studentmanagementproject3.service;

import com.itshala.studentmanagementproject3.dao.StudentDao;
import com.itshala.studentmanagementproject3.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    StudentDao studentDao;

    public Student addStudent(Student student){
       return studentDao.save(student);
    }


    public List<Student> getAllStudents(){
        return studentDao.findAll();
    }

    public Student getStudentById(int id){
        return studentDao.findById(id).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }



    public void updateStudent(Student student){
         studentDao.save(student);
    }

    public void deleteStudenById(int id){
        studentDao.deleteById(id);
    }
}
