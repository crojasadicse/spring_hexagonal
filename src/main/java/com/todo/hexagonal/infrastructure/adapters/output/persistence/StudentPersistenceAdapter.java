package com.todo.hexagonal.infrastructure.adapters.output.persistence;

import java.util.List;
import java.util.Optional;



import com.todo.hexagonal.application.ports.output.IStudentPersistencePort;
import com.todo.hexagonal.domain.model.Student;
import com.todo.hexagonal.infrastructure.adapters.output.persistence.mappers.StudentPersistenceMapper;
import com.todo.hexagonal.infrastructure.adapters.output.persistence.entities.StudentEntity;
import com.todo.hexagonal.infrastructure.adapters.output.persistence.repository.StudentRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.transaction.Transactional;


@ApplicationScoped
@Named("studentPersistenceAdapter")
@Transactional
public class StudentPersistenceAdapter implements IStudentPersistencePort {

    private final StudentRepository studentRepository;
    private final StudentPersistenceMapper studentMapper;

    @Inject
    public StudentPersistenceAdapter(StudentRepository studentRepository, StudentPersistenceMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }
    

    @Override
    public Student save(Student entity) {

        StudentEntity studentEntity = studentMapper.toEntity(entity);
        studentRepository.persist(studentEntity);
        studentRepository.flush();
        return studentMapper.toStudent(studentEntity);
    }

    @Override
    public Optional<Student> read(Long id) {

            return Optional.ofNullable(studentRepository.findById(id))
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
