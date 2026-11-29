package com.example.jdbc.repository;

import com.example.jdbc.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class StudentRepo {

        @PersistenceContext
    private EntityManager entityManager;

    //create
    @Transactional
    public void save(Student student){
         entityManager.persist(student);
    }

    //read
    public Student findbyId(Long id){
        return entityManager.find(Student.class, id);
    }

    //delete
    public void deleteStudent(Long id){
        entityManager.remove(id);
    }

//    //update
//
//    public void updateStudent(Long id, Student student){
//
//    }


}
