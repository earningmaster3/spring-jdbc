package com.example.jdbc.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDate;

@Entity
@Table(name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @Column(unique = true,nullable = false,length = 100)
    private String name;
    private int age;
    private LocalDate localDate;
    @Embedded
    private Address address;

    protected Student() {
    }

    public Student(Long id, String name, int age, LocalDate localDate, Address address) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.localDate = localDate;
        this.address = address;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setLocalDate(LocalDate localDate) {
        this.localDate = localDate;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }

    public Address getAddress() {
        return address;
    }
}
