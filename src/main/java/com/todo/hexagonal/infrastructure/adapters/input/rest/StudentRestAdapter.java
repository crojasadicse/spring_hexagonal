package com.todo.hexagonal.infrastructure.adapters.input.rest;


import com.todo.hexagonal.application.ports.input.IStudentServicePort;
import com.todo.hexagonal.domain.model.Student;
import com.todo.hexagonal.infrastructure.adapters.input.dto.StudentRequestDto;
import com.todo.hexagonal.infrastructure.adapters.input.dto.StudentResponseDto;
import com.todo.hexagonal.infrastructure.adapters.input.mappers.StudentMapperDto;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;

import java.util.List;





@ApplicationScoped
@Path("/students")
@RequiredArgsConstructor
public class StudentRestAdapter {

    private final IStudentServicePort studentServicePort;
    private final StudentMapperDto studentMapperDto;

    @GET
    @Path("/v1/api")
    public List<StudentResponseDto> findAll() {
        return studentMapperDto.toResponseDtoList(studentServicePort.findAll());
    }
    
    @GET
    @Path("/v1/api/{id}")
    public StudentResponseDto findById(@PathParam("id") Long id) {
        return studentMapperDto.toResponseDto(studentServicePort.read(id));
    }

    @POST
    @Path("/v1/api")
    public Response save(StudentRequestDto studentRequestDto) {
        Student student = studentMapperDto.toDomain(studentRequestDto);
        // return ResponseEntity.status(HttpStatus.CREATED)
        //         .body(studentMapperDto.toResponseDto(studentServicePort.save(student)));

        return Response.status(Response.Status.CREATED)
                .entity(studentMapperDto.toResponseDto(studentServicePort.save(student)))
                .build();
    }

    @PUT
    @Path("/v1/api/{id}")
    public Response update(@PathParam("id") Long id, StudentRequestDto studentRequestDto) {
        Student student = studentMapperDto.toDomain(studentRequestDto);
        return Response.ok(studentMapperDto.toResponseDto(studentServicePort.update(id,student))).build();
    }

    @DELETE
    @Path("/v1/api/{id}")
    public void delete(@PathParam("id") Long id) {
        studentServicePort.delete(id);
    }

}
