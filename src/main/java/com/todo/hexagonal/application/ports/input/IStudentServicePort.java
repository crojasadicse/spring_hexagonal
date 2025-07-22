package com.todo.hexagonal.application.ports.input;

import java.util.List;

import com.todo.hexagonal.commons.ICrudCommons;
import com.todo.hexagonal.domain.model.Student;

public interface IStudentServicePort extends ICrudCommons<Student, Long> {

    List<Student> findAll();

    // Additional methods specific to student service can be defined here
    // For example:
    // List<Student> findByLastName(String lastName);
    // List<Student> findAllByCourseId(Long courseId);

}
