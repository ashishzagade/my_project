package com.java.sms.service;

import com.java.sms.entity.Student;
import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();
    void saveStudent(Student student);
    Student getStudentById(Long id);
    void deleteStudentById(Long id);
}
