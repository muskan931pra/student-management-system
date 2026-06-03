package com.muskan.demo.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.util.List;

@Entity
@Table(name = "students")
public class Student {

    @Id     // ← primary key!
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // ↑ auto increment ID!
    private int id;

    @NotBlank(message = "Name cannot be empty!")
    @Size(min = 3, max = 20, message = "Name must be 3 to 20 character!")
    private String name;

    @NotBlank(message = "Email cannot be empty!")
    @Email(message = "Invalid email format!")
    private String email;

    @Min(value = 18, message = "Age must be atleast 18!")
    @Max(value = 100, message = "Age must be under 100!")
    private int age;

    @JsonManagedReference   ///to prevent infinite
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    private List<Course> courses;

    @JsonIgnoreProperties("studentList")
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    public Student(){};
    public Student(String name, String email, int age, List<Course> courses){
        this.name = name;
        this.email = email;
        this.age = age;
        this.courses = courses;
    }
    public int getId(){ return id; }
    public void setId(int id){ this.id = id; }

    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }

    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email = email; }

    public int getAge(){ return age; }
    public void setAge(int age){ this.age = age; }

    public List<Course> getCourses() {
        return courses;
    }
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public Department getDepartment() {
        return department;
    }
}
