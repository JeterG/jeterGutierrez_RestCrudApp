package com.mthree.studentDb.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.mthree.studentDb.entity.Student;

import com.mthree.studentDb.repository.StudentRepository;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAllstudents() {
        return studentRepository.findAll();
    }

    public Student getstudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student addstudent(Student student) {
        return studentRepository.save(student);
    }

    public void deletestudent(Long id) {
        studentRepository.deleteById(id);
    }

    public Student updatestudent(Long id, Student student) {

        Student currentStudent = studentRepository.findById(id).orElseThrow();

        if (currentStudent != null) {
            currentStudent.setName(student.getName());
            currentStudent.setFees(student.getFees());
            currentStudent.setsubName(student.getsubName());

            return studentRepository.save(currentStudent);
        }
        return null;
    }

}
