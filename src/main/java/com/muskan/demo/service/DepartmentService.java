package com.muskan.demo.service;

import com.muskan.demo.dto.DepartmentDto;
import com.muskan.demo.dto.StudentDto;
import com.muskan.demo.exception.DepartmentNotFountException;
import com.muskan.demo.model.Department;
import com.muskan.demo.model.Student;
import com.muskan.demo.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    @Autowired
    DepartmentRepository deptRepo;

    public DepartmentDto addDepartment(Department department){
        Department saved = deptRepo.save(department);
        return new DepartmentDto(saved);
    }

    public Page<DepartmentDto> getAllDepartments(int page, int size, String sortBy){
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());

        return deptRepo.findAll(pageable).map(DepartmentDto::new);
    }

    public DepartmentDto getDepartmentById(int id){
        Department department = deptRepo.findById(id)
                .orElseThrow(()->
                        new DepartmentNotFountException(id));
        return new DepartmentDto(department);
    }

    public DepartmentDto updateDepartment(int id, Department dept){
        Department existing = deptRepo.findById(id)
                .orElseThrow(()->new DepartmentNotFountException(id));

        existing.setName(dept.getName());
        existing.setDescription(dept.getDescription());
        Department saved = deptRepo.save(existing);
        return new DepartmentDto(saved);
    }

    public String deleteDepartment(int id){
        if(!deptRepo.existsById(id)){
            throw new DepartmentNotFountException(id);
        }
        deptRepo.deleteById(id);
        return "Department deleted successfully!";
    }

    public List<StudentDto> getStudentsByDepartment(int id){
        Department department = deptRepo.findById(id)
                .orElseThrow(()->new DepartmentNotFountException(id));

        return department.getStudentList().stream().map(StudentDto::new).collect(Collectors.toList());
    }
}
