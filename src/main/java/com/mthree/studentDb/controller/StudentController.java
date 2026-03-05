package com.mthree.studentDb.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mthree.studentDb.service.StudentService;
import com.mthree.studentDb.entity.Student;

// [
//     {
//         "id": 11,
//         "name": "first memeber",
//         "fees": 50.0,
//         "subName": "still the first member"
//     },
//     {
//         "id": 100,
//         "name": "not the first member",
//         "fees": 1000.0,
//         "subName": "can you figure it out"
//     }
// ]
@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public Student addNewstudent(@RequestBody Student student) {
        return studentService.addstudent(student);
    }

    @GetMapping
    public List<Student> getAllstudents() {
        return studentService.getAllstudents();
    }

    @GetMapping("/{id}")
    public Student getstudentById(@PathVariable("id") long id) {
        return studentService.getstudentById(id);
    }

    @DeleteMapping("/{id}")
    public void deletestudentById(@PathVariable("id") long id) {
        studentService.deletestudent(id);
    }

    @PutMapping("/{id}")
    public Student updatestudent(@PathVariable("id") Long id, @RequestBody Student student) {
        return studentService.updatestudent(id, student);
    }
}
