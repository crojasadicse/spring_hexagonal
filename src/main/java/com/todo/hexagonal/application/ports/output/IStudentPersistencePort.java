package com.todo.hexagonal.application.ports.output;

import java.util.List;

import com.todo.hexagonal.commons.ICrudCommonsPersistence;
import com.todo.hexagonal.domain.model.Student;

public interface IStudentPersistencePort extends ICrudCommonsPersistence<Student, Long> {

    List<Student> findAll();

}
