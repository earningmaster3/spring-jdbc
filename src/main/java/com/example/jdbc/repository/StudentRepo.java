package com.example.jdbc.repository;

import com.example.jdbc.model.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepo {

    private String url = "jdbc:postgresql://localhost:5432/firstjava";
    private String username = "postgres";
    private String password= "12345";

    private JdbcTemplate jdbcTemplate;
    private StudentRowMapper studentRowMapper = new StudentRowMapper();

    //alterative use of studentrowmaper

//    private RowMapper<Student> rowMapper = new BeanPropertyRowMapper<>(Student.class);

    public StudentRepo(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate=jdbcTemplate;
    }
    public Student createStudent(Student student){
        String sql = """
                INSERT INTO student(name,age)
                VALUES(?,?) 
                """;
        int rowUpdated = jdbcTemplate.update(sql,student.getName(),student.getAge());
        if(rowUpdated ==1 ){
            System.out.println("create student sucessful:"+ student);
        }else {
            System.out.println("creation failed");
        }
        return student;
    }

    public Student updateStudent(Long id, Student student){
        String sql = """
                UPDATE student
                SET name = ?, age = ?
                WHERE id = ?
                """;

        int rowsUpdated = jdbcTemplate.update(
                sql,
                student.getName(),
                student.getAge(),
                id
        );
        if(rowsUpdated ==1 ){
            System.out.println("create student sucessful:"+ student);
        }else {
            System.out.println("creation failed");
        }
        student.setId(id);
        return student;
    }

    public List<Student> getallStudent(){
        String sql = """
                SELECT id,name,age FROM student
                """;

        List<Student> students = jdbcTemplate.query(sql,studentRowMapper);

        return students ;
    }

}
