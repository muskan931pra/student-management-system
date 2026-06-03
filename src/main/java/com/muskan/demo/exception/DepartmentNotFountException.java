package com.muskan.demo.exception;

public class DepartmentNotFountException extends RuntimeException{
    public DepartmentNotFountException(int id){
        super("Department not found with id: "+id);
    }
}
