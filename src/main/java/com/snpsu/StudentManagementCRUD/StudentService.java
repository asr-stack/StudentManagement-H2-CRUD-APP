package com.snpsu.StudentManagementCRUD;

// this class will handle practically all the CRUD Operations
// it does this by implementing an interface that we created

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo){
        this.repo = repo;
    }

    // method to display all the students
    public List<student>getAll(){// user defined
        return repo.findAll(); // built in
        // Same as SELECT * FROM student
    }

    // Fetch students by their id's
    public student getById(Long id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found!"));
    }

    // this method saves the student into the database
    public void save(student std){
        repo.save(std);
    }

    // this method deletes the student base on their id
    public void delete(Long id){
        repo.deleteById(id);
    }

}
