package com.todo.hexagonal.infrastructure.adapters.output.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todo.hexagonal.infrastructure.adapters.output.persistence.entities.StudentEntity;

public interface IStudentRepository  extends JpaRepository<StudentEntity, Long> {

    // Additional query methods can be defined here if needed

}
