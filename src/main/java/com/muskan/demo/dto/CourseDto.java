package com.muskan.demo.dto;

import com.muskan.demo.model.Course;

public class CourseDto {
    private int id;
    private String name;
    private String duration;
    private String studentName;

    public CourseDto(){}
    public CourseDto(Course course){
        this.id = course.getId();
        this.name = course.getName();
        this.duration = course.getDuration();
        if(course.getStudent() != null){
            this.studentName = course.getStudent().getName();
        }
    }

    public int getId() {return id; }
    public void setId(int id) {this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name;}

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getStudentName() {return studentName;}
    public void setStudentName(String studentName){ this.studentName = studentName; }
}
