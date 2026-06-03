package com.muskan.demo.service;

import com.muskan.demo.dto.StudentDto;
import com.muskan.demo.exception.DepartmentNotFountException;
import com.muskan.demo.exception.StudentNotFoundException;
import com.muskan.demo.model.Department;
import com.muskan.demo.model.Student;
import com.muskan.demo.repository.DepartmentRepository;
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
public class StudentService {

    @Autowired
    StudentRepository repo;

    @Autowired
    DepartmentRepository deptRepo;

    public Page<StudentDto> getAllStudentPaginated(int page, int size, String sortBy){
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        Page<Student> students = repo.findAll(pageable);

        return students.map(student -> new StudentDto(student));
    }

    public StudentDto getStudentById(int id){
        Student student = repo.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        return new StudentDto(student);
    }

    public StudentDto addStudent(Student student){
        Student saved = repo.save(student);
        return new StudentDto(saved);
    }

    public String deleteStudent(int id){
        if(!repo.existsById(id)){
            throw new StudentNotFoundException(id);
        }
        repo.deleteById(id);
        return "Student deleted successfully !!!";
    }

    public StudentDto putStudent(int id, Student updatedStudent){
        Student existing = getStudentFromRepo(id);
        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setAge(updatedStudent.getAge());

        if(updatedStudent.getDepartment() != null) {
            Department department = deptRepo.findById(updatedStudent.getDepartment().getId())
                            .orElseThrow(() -> new DepartmentNotFountException(updatedStudent.getDepartment().getId()));

            existing.setDepartment(department);
        }
        Student saved = repo.save(existing);
        return new StudentDto(saved);
    }

    public List<StudentDto> getStudentByName(String name){
        List<Student> find = repo.findByName(name);
        return find.stream().map((f)-> new StudentDto(f)).collect(Collectors.toList());
    }

    public List<StudentDto> getStudentAboveAge(int age){
        List<Student> find = repo.findByAgeIsGreaterThan(age);

        return find.stream().map((f)->new StudentDto(f)).collect(Collectors.toList());
    }

    public Page<StudentDto> searchStudents(String name, int page, int size){
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<Student> search = repo.findByNameContaining(name, pageable);
        return search.map((s)->new StudentDto(s));
    }

    public Student getStudentFromRepo(int id){
        return repo.findById(id)
                .orElseThrow(()-> new StudentNotFoundException(id));
    }
}
