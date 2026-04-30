package com.todo.hexagonal.infrastructure.bean;



import com.todo.hexagonal.application.ports.input.IStudentServicePort;
import com.todo.hexagonal.application.ports.output.IStudentPersistencePort;
import com.todo.hexagonal.application.service.StudentService;
import com.todo.hexagonal.infrastructure.adapters.output.persistence.StudentPersistenceAdapter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Named;


@ApplicationScoped
public class StudentBeanConfiguration {

    @Produces
    @Named("IStudentPersistencePort")
    public IStudentPersistencePort studentPersistencePort(StudentPersistenceAdapter adapter) {
        return adapter;
    }

    @Produces
    @Named("IStudentServicePort")
    public IStudentServicePort studentService(@Named("IStudentPersistencePort") IStudentPersistencePort studentPersistencePort) {
        return new StudentService(studentPersistencePort);
    }
}