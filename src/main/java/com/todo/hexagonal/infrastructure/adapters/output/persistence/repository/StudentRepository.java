package com.todo.hexagonal.infrastructure.adapters.output.persistence.repository;



import com.todo.hexagonal.infrastructure.adapters.output.persistence.entities.StudentEntity;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;



@ApplicationScoped
public class StudentRepository implements PanacheRepositoryBase<StudentEntity, Long> {

    // Additional query methods can be defined here if needed

}
