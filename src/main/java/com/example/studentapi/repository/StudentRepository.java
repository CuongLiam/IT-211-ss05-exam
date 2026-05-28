package com.example.studentapi.repository;

import com.example.studentapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
//JpaRepository<Student, Long> cung cấp sẵn các hàm:
//
//findAll()
//findById()
//save()
//delete()
//existsById()