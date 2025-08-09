package com.example.jdbcdemo.service;

import com.example.jdbcdemo.model.Student;
import com.example.jdbcdemo.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepo repo;

    public StudentRepo getRepo() {
        return repo;
    }
    @Autowired
    public void setRepo(StudentRepo repo) {
        this.repo = repo;
    }
    public void add(Student s)
    {
//        System.out.println("Added");
        repo.save(s);
    }
}
