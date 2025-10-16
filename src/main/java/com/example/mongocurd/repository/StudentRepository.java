package com.example.mongocurd.repository;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.mongocurd.model.Student;

public interface StudentRepository extends MongoRepository<Student, String>{

}
