package com.muskan.demo.repository;

import com.muskan.demo.model.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    // Way 1 → Derived query
    List<Student> findByName(String name);
    List<Student> findByAgeIsGreaterThan(int Age);
    Page<Student> findByNameContaining(String name, Pageable pageable);

    // Way 2 → JPQL
    @Query("Select s from Student s where s.age > :age")
    List<Student> findStudentsAboveAge(@Param("age") int age);

    // Way 3 → Native SQL
    @Query(value = "Select * from students where age > :age", nativeQuery = true)
    List<Student> findStudentsAboveAgeNative(@Param("age") int age);
}
