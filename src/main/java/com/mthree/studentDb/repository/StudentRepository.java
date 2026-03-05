package com.mthree.studentDb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mthree.studentDb.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}