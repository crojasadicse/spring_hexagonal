package com.todo.hexagonal.infrastructure.adapters.input.mappers;

import java.util.List;
import java.util.stream.Collectors;


import com.todo.hexagonal.domain.model.Student;
import com.todo.hexagonal.infrastructure.adapters.input.dto.StudentRequestDto;
import com.todo.hexagonal.infrastructure.adapters.input.dto.StudentResponseDto;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class StudentMapperDto {

    public Student toDomain(StudentRequestDto studentRequestDto) {
        if (studentRequestDto == null) {
            return null;
        }
        return Student.builder()
                .name(studentRequestDto.getName())
                .lastname(studentRequestDto.getLastname())
                .address(studentRequestDto.getAddress())
                .email(studentRequestDto.getEmail())
                .build();
    }

    public List<StudentResponseDto> toResponseDtoList(List<Student> students) {
        if (students == null) {
            return null;
        }
        return students.stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public StudentRequestDto toRequestDto(Student student) {
        if (student == null) {
            return null;
        }
        return StudentRequestDto.builder()
                .name(student.getName())
                .lastname(student.getLastname())
                .address(student.getAddress())
                .email(student.getEmail())
                .build();
    }

    public StudentResponseDto toResponseDto(Student student) {
        if (student == null) {
            return null;
        }
        return StudentResponseDto.builder()
                .id(student.getId())
                .name(student.getName())
                .lastname(student.getLastname())
                .address(student.getAddress())
                .email(student.getEmail())
                .build();
    }

}
