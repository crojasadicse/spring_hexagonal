package com.todo.hexagonal.infrastructure.adapters.output.persistence.mappers;

import java.util.List;



import com.todo.hexagonal.domain.model.Student;
import com.todo.hexagonal.infrastructure.adapters.output.persistence.entities.StudentEntity;

import jakarta.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class StudentPersistenceMapper {

    public StudentEntity toEntity(Student student) {
        if (student == null) {
            return null;
        }
        return StudentEntity.builder()
                .id(student.getId())
                .name(student.getName())
                .lastname(student.getLastname())
                .address(student.getAddress())
                .email(student.getEmail())
                .build();
    }

    public Student toStudent(StudentEntity studentEntity) {
        if (studentEntity == null) {
            return null;
        }
        return Student.builder()
                .id(studentEntity.getId())
                .name(studentEntity.getName())
                .lastname(studentEntity.getLastname())
                .address(studentEntity.getAddress())
                .email(studentEntity.getEmail())
                .build();
    }

    List<StudentEntity> toEntityList(List<Student> students) {
        return students.stream()
                .map(this::toEntity)
                .toList();
    }

    List<Student> toDomainList(List<StudentEntity> studentEntities) {
        return studentEntities.stream()
                .map(this::toStudent)
                .toList();
    }

}
