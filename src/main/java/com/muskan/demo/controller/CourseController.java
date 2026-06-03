package com.muskan.demo.controller;

import com.muskan.demo.dto.CourseDto;
import com.muskan.demo.model.Course;
import com.muskan.demo.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Courses API with Student", description = "Operation to get and create student courses")
@RestController
@RequestMapping("/students")
public class CourseController {
    @Autowired
    CourseService courseService;


    @PostMapping("/{studentId}/courses")
    public ResponseEntity<CourseDto> addCourse(@PathVariable int studentId, @RequestBody Course course){
        return ResponseEntity.status(201).body(courseService.addCourse(studentId, course));
    }

    @GetMapping("/{studentId}/courses")
    public ResponseEntity<List<CourseDto>> getCoursesByStudentId(@PathVariable int studentId){
        return ResponseEntity.status(200).body(courseService.getCoursesByStudent(studentId));
    }
}
