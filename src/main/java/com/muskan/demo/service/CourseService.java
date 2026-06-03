package com.muskan.demo.service;

import com.muskan.demo.dto.CourseDto;
import com.muskan.demo.exception.StudentNotFoundException;
import com.muskan.demo.model.Course;
import com.muskan.demo.model.Student;
import com.muskan.demo.repository.CourseRepository;
import com.muskan.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    @Autowired
    CourseRepository courseRepository;

    @Autowired
    StudentRepository studentRepository;

    public Page<CourseDto> getAllCourses(int page, int size, String sortBy){
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        Page<Course> courses = courseRepository.findAll(pageable);

        return  courses.map(CourseDto::new);
    }
    public CourseDto addCourse(int studentId, Course course){
        Student student = studentRepository.findById(studentId)
                .orElseThrow(()-> new StudentNotFoundException(studentId));
        course.setStudent(student);
        Course saved = courseRepository.save(course);
        return new CourseDto(saved);
    }
    public CourseDto getCourseById(int id){
        Course course = courseRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Course not found with id: "+id));
        return new CourseDto(course);
    }
    public List<CourseDto> getCoursesByStudent(int studentId){
        return courseRepository.findByStudentId(studentId)
                .stream().map(CourseDto::new).collect(Collectors.toList());
    }
    public String deleteCourse(int courseId){
        courseRepository.deleteById(courseId);
        return "Course deleted !!!";
    }
    public CourseDto updateCourse(int id, Course updated){
        Course existing = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: "+id));
        existing.setName(updated.getName());
        existing.setDuration(updated.getDuration());
        Course saved = courseRepository.save(existing);
        return new CourseDto(existing);
    }
}
