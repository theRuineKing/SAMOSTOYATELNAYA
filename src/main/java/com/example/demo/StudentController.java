package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/")
    public List<Student> getAllStudents() {
        return new ArrayList<>(studentRepository.findAll());
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable("id") long id) {
        Optional<Student> studentData = studentRepository.findById(id);
        if (studentData.isPresent()) return studentData.get();
        else throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/")
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(new Student(student.getFullName(), student.getGrade(), student.getEmail(), student.isActive()));
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable("id") long id, @RequestBody Student student) {
        Optional<Student> studentData = studentRepository.findById(id);
        if (studentData.isPresent()) {
            Student _student = studentData.get();
            _student.setFullName(student.getFullName());
            _student.setGrade(student.getGrade());
            _student.setEmail(student.getEmail());
            _student.setActive(student.isActive());
            return studentRepository.save(_student);
        } else throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public HttpStatus deleteStudent(@PathVariable("id") long id) {
        studentRepository.deleteById(id);
        return HttpStatus.NO_CONTENT;
    }

    @GetMapping("/grade/{grade}")
    public List<Student> findByGrade(@PathVariable("grade") int grade) {
        return studentRepository.findByGrade(grade);
    }
}