package com.muskan.demo.controller;

import com.muskan.demo.dto.DepartmentDto;
import com.muskan.demo.dto.StudentDto;
import com.muskan.demo.model.Department;
import com.muskan.demo.model.Student;
import com.muskan.demo.service.DepartmentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Department API", description = "CRUD operations for departments")
@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    DepartmentService service;

    @PostMapping
    public ResponseEntity<DepartmentDto> addDepartment(@Valid @RequestBody Department department){
        return ResponseEntity.status(201).body(service.addDepartment(department));
    }

    @GetMapping
    public ResponseEntity<Page<DepartmentDto>> getAllDepartment(
            @RequestParam (defaultValue = "0") int page,
            @RequestParam (defaultValue = "10") int size,
            @RequestParam (defaultValue = "id") String sortBy
    ){
        return ResponseEntity.ok(service.getAllDepartments(page, size, sortBy));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDto> getDepartmentById(@PathVariable int id){
        return ResponseEntity.ok(service.getDepartmentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartmentDto> updateDepartment(@PathVariable int id, @Valid @RequestBody Department updateDepartment){
        return ResponseEntity.ok(service.updateDepartment(id, updateDepartment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartment(@PathVariable int id){
        return ResponseEntity.ok(service.deleteDepartment(id));
    }

    @GetMapping("/{id}/students")
    public ResponseEntity<List<StudentDto>> getStudentByDepartment(@PathVariable int id){
        return ResponseEntity.ok(service.getStudentsByDepartment(id));
    }
}
