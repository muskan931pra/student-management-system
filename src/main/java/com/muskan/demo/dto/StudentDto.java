package com.muskan.demo.dto;

import com.muskan.demo.model.Student;

public class StudentDto {
    private int id;
    private String name;
    private String email;
    private int age;
    private String departmentName;

    public StudentDto(){}

    public StudentDto(Student student){
        this.id = student.getId();
        this.name = student.getName();
        this.email = student.getEmail();
        this.age = student.getAge();
        if(student.getDepartment() != null) {
            this.departmentName = student.getDepartment().getName();
        }
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName;}
}
