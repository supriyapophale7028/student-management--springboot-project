package com.itshala.studentmanagementproject3.dao;

import com.itshala.studentmanagementproject3.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentDao extends JpaRepository<Student,Integer> {


}
