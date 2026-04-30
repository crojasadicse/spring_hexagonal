package com.todo.hexagonal.application.service;


import java.util.List;




import com.todo.hexagonal.application.ports.input.IStudentServicePort;
import com.todo.hexagonal.application.ports.output.IStudentPersistencePort;
import com.todo.hexagonal.domain.model.Student;






public class StudentService implements IStudentServicePort  {

    private final IStudentPersistencePort studentPersistencePort;

    public StudentService(IStudentPersistencePort studentPersistencePort) {
        this.studentPersistencePort = studentPersistencePort;
    }

    @Override
    public Student save(Student entity) {
       return this.studentPersistencePort.save(entity);
    }

    @Override
    public Student read(Long id) {
        return studentPersistencePort.read(id).orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    @Override
    public Student update(Long id, Student entity) {
        return null;
        // return this.studentPersistencePort.read(id)
        //     .map(existingStudent -> {
        //         // Assuming the entity has an ID field that is used to identify it
        //         if (!existingStudent.getId().equals(entity.getId())) {
        //             throw new RuntimeException("Student ID mismatch");
        //         }
        //     BeanUtils.copyProperties(entity, existingStudent, "id");
        //         return studentPersistencePort.save(existingStudent);
        //     })
        //     .orElseThrow(() -> new RuntimeException("Student not found with id: " + entity.getId()));
    }

    @Override
    public void delete(Long id) {
        this.studentPersistencePort.read(id)
        .ifPresentOrElse(
            student -> studentPersistencePort.delete(id),
            () -> {
                throw new RuntimeException("Student not found with id: " + id);
            }
        );

    }

    @Override
    public List<Student> findAll() {
        return studentPersistencePort.findAll();
    }

}
