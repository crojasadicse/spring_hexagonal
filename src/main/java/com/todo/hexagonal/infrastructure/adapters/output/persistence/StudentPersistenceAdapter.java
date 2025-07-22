package com.todo.hexagonal.infrastructure.adapters.output.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.todo.hexagonal.application.ports.output.IStudentPersistencePort;
import com.todo.hexagonal.domain.model.Student;
import com.todo.hexagonal.infrastructure.adapters.output.persistence.mappers.StudentPersistenceMapper;
import com.todo.hexagonal.infrastructure.adapters.output.persistence.repository.IStudentRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class StudentPersistenceAdapter implements IStudentPersistencePort {

    private final IStudentRepository studentRepository;
    private final StudentPersistenceMapper studentMapper;
    

    @Override
    public Student save(Student entity) {
        return studentMapper.toStudent(
                studentRepository.save(studentMapper.toEntity(entity)));
    }

    @Override
    public Optional<Student> read(Long id) {
            return studentRepository.findById(id)
                    .map(studentMapper::toStudent); 
    }

    @Override
    public void delete(Long id) {
        studentRepository.deleteById(id);
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toStudent)
                .toList();
    }

}
