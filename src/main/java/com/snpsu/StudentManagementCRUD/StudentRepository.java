package com.snpsu.StudentManagementCRUD;

import org.springframework.data.jpa.repository.JpaRepository;

// jpa helps to connect to the database and perform operations
// it helps with lots of built-in methods that are used for CRUD Operations
public interface StudentRepository extends JpaRepository<student, Long> {
}
