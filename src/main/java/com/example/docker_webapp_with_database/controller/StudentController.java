package com.example.docker_webapp_with_database.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.docker_webapp_with_database.model.Student;
import com.example.docker_webapp_with_database.repository.StudentRepo;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentRepo repo;

    @GetMapping(value="/students")
    public List<Student> getAllStuds() {
        return repo.findAll();
    }

    @GetMapping(value="/students/{id}")
    public Student getOneStud(@PathVariable Integer id) {
        return repo.findById(id).orElse(null);
    }

    @PostMapping(value="/students")
    public Student addStud(@RequestBody Student student) {
        return repo.save(student);
    }

}
