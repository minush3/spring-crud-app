package com.student.springcrud.dto;

import com.student.springcrud.model.Student;

public class StudentMapper {


    // Convert Student Entity → StudentDTO
    public static StudentDTO toDTO(Student student) {

        return new StudentDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse()
        );
    }


    // Convert StudentDTO → Student Entity
    public static Student toEntity(StudentDTO studentDTO) {

        Student student = new Student();

        student.setId(studentDTO.getId());
        student.setName(studentDTO.getName());
        student.setEmail(studentDTO.getEmail());
        student.setCourse(studentDTO.getCourse());

        return student;
    }
}