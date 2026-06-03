package com.muskan.demo.controller;

import com.muskan.demo.dto.StudentDto;
import com.muskan.demo.model.Student;
import com.muskan.demo.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Tag(name = "Student API", description = "CRUD operations for students")
@RestController
@RequestMapping("/students") //base URL for all endpoints
public class StudentController {

    @Autowired
    StudentService service;

    @Operation(summary = "Get all students with pagination")
    @GetMapping
    public ResponseEntity<Page<StudentDto>> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy
        ){
        return ResponseEntity.ok(service.getAllStudentPaginated(page, size, sortBy));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable int id){
        return ResponseEntity.ok(service.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> addStudent(@Valid @RequestBody Student student){
        return ResponseEntity.status(201).body(service.addStudent(student));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id){
        return ResponseEntity.ok(service.deleteStudent(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> putStudent(
            @PathVariable int id,
            @Valid @RequestBody Student updatedStudent){
        return ResponseEntity.ok(service.putStudent(id, updatedStudent));
    }

    @Operation(summary = "Get students by name")
    @GetMapping("/name/{name}")
    public ResponseEntity<List<StudentDto>> getStudentByName(@PathVariable String name){
        return ResponseEntity.ok(service.getStudentByName(name));
    }

    @Operation(summary = "Get all students above the given age")
    @GetMapping("/age/{aboveAge}")
    public ResponseEntity<List<StudentDto>> getStudentAboveAge(@PathVariable int aboveAge){
        return ResponseEntity.ok(service.getStudentAboveAge(aboveAge));
    }

    @Operation(summary = "Search students with pagination")
    @GetMapping("/search")
    public ResponseEntity<Page<StudentDto>> search(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){
        return ResponseEntity.ok(service.searchStudents(name, page, size));
    }
}
