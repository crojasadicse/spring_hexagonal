package com.todo.hexagonal.infrastructure.bean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.todo.hexagonal.application.ports.input.IStudentServicePort;
import com.todo.hexagonal.application.ports.output.IStudentPersistencePort;
import com.todo.hexagonal.application.service.StudentService;
import com.todo.hexagonal.infrastructure.adapters.output.persistence.StudentPersistenceAdapter;

@Configuration
public class StudentBeanConfiguration {

    @Bean
    public IStudentPersistencePort studentPersistencePort(StudentPersistenceAdapter adapter) {
        return adapter;
    }

    @Bean
    public IStudentServicePort studentService(IStudentPersistencePort studentPersistencePort) {
        return new StudentService(studentPersistencePort);
    }
}