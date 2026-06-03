package com.muskan.demo.service;

import com.muskan.demo.dto.StudentDto;
import com.muskan.demo.exception.StudentNotFoundException;
import com.muskan.demo.model.Student;
import com.muskan.demo.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    StudentRepository repo;

    @InjectMocks
    StudentService service;

    Student student1;
    Student student2;

    @BeforeEach
    void setUp() {
        student1 = new Student();
        student1.setName("Muskan");
        student1.setEmail("muskan@gmail.com");
        student1.setAge(22);

//        student2 = new Student();
//        student2.setName("Laxman");
//        student2.setEmail("Laxman@gmail.com");
//        student2.setAge(28);
    }

    @Test
    void getAllStudentPaginated() {
        // Arrang
        Pageable pageable = PageRequest.of(0, 10, Sort.by("id").ascending());
        Page<Student> fakePage = new PageImpl<>(List.of(student1));

        when(repo.findAll(pageable))
                .thenReturn(fakePage);
        //Act
        Page<StudentDto> result = service.getAllStudentPaginated(0, 10, "id");

        //Assert
        assertEquals(1, result.getTotalElements());
        assertEquals("Muskan", result.getContent().get(0).getName());
    }

    @Test
    void getStudentById() {
        when(repo.findById(1))
                .thenReturn(Optional.of(student1));

        StudentDto result = service.getStudentById(1);

        assertNotNull(result);
        assertEquals("Muskan", result.getName());
    }

    @Test
    void getStudentById_NotFound() {
        when(repo.findById(5))
                .thenReturn(Optional.empty());

        assertThrows(
                StudentNotFoundException.class,
                () -> service.getStudentById(5)
        );
    }

    @Test
    void addStudent() {
        when(repo.save(student1))
                .thenReturn(student1);

        StudentDto result = service.addStudent(student1);

        assertNotNull(result);
        assertEquals("Muskan", result.getName());

        verify(repo, times(1)).save(student1);
    }

    @Test
    void deleteStudent() {
        when(repo.existsById(1))
                .thenReturn(true);
        String result = service.deleteStudent(1);
        assertEquals("Student deleted successfully !!!", result);
        verify(repo, times(1)).deleteById(1);
    }
}