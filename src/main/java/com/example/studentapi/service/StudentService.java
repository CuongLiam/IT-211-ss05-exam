package com.example.studentapi.service;

import com.example.studentapi.dto.StudentPatchDTO;
import com.example.studentapi.dto.StudentRequestDTO;
import com.example.studentapi.dto.StudentResponseDTO;
import com.example.studentapi.entity.Student;
import com.example.studentapi.mapper.StudentMapper;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toResponseDTO)
                .toList();
    }

    public Optional<StudentResponseDTO> getStudentById(Long id) {
        return studentRepository.findById(id)
                .map(studentMapper::toResponseDTO);
    }

    public StudentResponseDTO createStudent(StudentRequestDTO requestDTO) {
        Student student = studentMapper.toEntity(requestDTO);
        Student savedStudent = studentRepository.save(student);
        return studentMapper.toResponseDTO(savedStudent);
    }

    public Optional<StudentResponseDTO> updateStudent(Long id, StudentRequestDTO requestDTO) {
        return studentRepository.findById(id)
                .map(existingStudent -> {
                    studentMapper.updateEntityFromRequestDTO(existingStudent, requestDTO);
                    Student updatedStudent = studentRepository.save(existingStudent);
                    return studentMapper.toResponseDTO(updatedStudent);
                });
    }

    public Optional<StudentResponseDTO> patchStudent(Long id, StudentPatchDTO patchDTO) {
        return studentRepository.findById(id)
                .map(existingStudent -> {
                    if (patchDTO.getFullName() != null) {
                        existingStudent.setFullName(patchDTO.getFullName());
                    }

                    if (patchDTO.getEmail() != null) {
                        existingStudent.setEmail(patchDTO.getEmail());
                    }

                    if (patchDTO.getGpa() != null) {
                        existingStudent.setGpa(patchDTO.getGpa());
                    }

                    Student updatedStudent = studentRepository.save(existingStudent);
                    return studentMapper.toResponseDTO(updatedStudent);
                });
    }

    public boolean deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }

    public boolean isInvalidRequest(StudentRequestDTO requestDTO) {
        return requestDTO.getFullName() == null
                || requestDTO.getFullName().isBlank()
                || requestDTO.getEmail() == null
                || requestDTO.getEmail().isBlank()
                || requestDTO.getGpa() == null;
    }

    public boolean isInvalidPatch(StudentPatchDTO patchDTO) {
        return patchDTO.getFullName() == null
                && patchDTO.getEmail() == null
                && patchDTO.getGpa() == null;
    }
}