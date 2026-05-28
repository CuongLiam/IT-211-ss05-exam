package com.example.studentapi.mapper;

import com.example.studentapi.dto.StudentRequestDTO;
import com.example.studentapi.dto.StudentResponseDTO;
import com.example.studentapi.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public Student toEntity(StudentRequestDTO requestDTO){
        Student student = new Student();

        student.setFullName(requestDTO.getFullName());
        student.setEmail(requestDTO.getEmail());
        student.setGpa(requestDTO.getGpa());

        return student;
    }

    public StudentResponseDTO toResponseDTO(Student student){
        return new StudentResponseDTO(
          student.getId(),
          student. getFullName(),
          student.getEmail(),
          student.getGpa()
        );
    }

    public void updateEntityFromRequestDTO(Student student, StudentRequestDTO requestDTO){
        student.setFullName(requestDTO.getFullName());
        student.setEmail(requestDTO.getEmail());
        student.setGpa(requestDTO.getGpa());
    }
}
