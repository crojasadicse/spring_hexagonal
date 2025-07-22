package com.todo.hexagonal.infrastructure.adapters.input.rest;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.todo.hexagonal.application.ports.input.IStudentServicePort;
import com.todo.hexagonal.domain.model.Student;
import com.todo.hexagonal.infrastructure.adapters.input.dto.StudentRequestDto;
import com.todo.hexagonal.infrastructure.adapters.input.dto.StudentResponseDto;
import com.todo.hexagonal.infrastructure.adapters.input.mappers.StudentMapperDto;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentRestAdapter {

    private final IStudentServicePort studentServicePort;
    private final StudentMapperDto studentMapperDto;

    @GetMapping("/v1/api")
    public List<StudentResponseDto> findAll() {
        return studentMapperDto.toResponseDtoList(studentServicePort.findAll());
    }
    
    @GetMapping("/v1/api/{id}")
    public StudentResponseDto findById(@PathVariable Long id) {
        return studentMapperDto.toResponseDto(studentServicePort.read(id));
    }

    @PostMapping("/v1/api")
    public ResponseEntity<StudentResponseDto> save(@RequestBody StudentRequestDto studentRequestDto) {
        Student student = studentMapperDto.toDomain(studentRequestDto);
        // return ResponseEntity.status(HttpStatus.CREATED)
        //         .body(studentMapperDto.toResponseDto(studentServicePort.save(student)));

        return new ResponseEntity<>(studentMapperDto.toResponseDto(studentServicePort.save(student)), HttpStatus.CREATED);
    }

    @PutMapping("/v1/api/{id}")
    public StudentResponseDto update(@PathVariable Long id, @RequestBody StudentRequestDto studentRequestDto) {
        Student student = studentMapperDto.toDomain(studentRequestDto);
        return studentMapperDto.toResponseDto(studentServicePort.update(id,student));
    }

    @DeleteMapping("/v1/api/{id}")
    public void delete(@PathVariable Long id) {
        studentServicePort.delete(id);
    }

}
