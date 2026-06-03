package com.muskan.demo.dto;

import com.muskan.demo.model.Department;

public class DepartmentDto {
    private int id;
    private String name;
    private String description;
    private int totalStudent;

    public DepartmentDto(){}
    public DepartmentDto(Department department){
        this.id = department.getId();
        this.name = department.getName();
        this.description = department.getDescription();
        if(department.getStudentList() != null){
            this.totalStudent = department.getStudentList().size();
        }
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id;}

    public String getName() { return name;}
    public void setName(String name) { this.name = name;}

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getTotalStudent() { return totalStudent; }
    public void setTotalStudent(int totalStudent) { this.totalStudent = totalStudent; }
}
