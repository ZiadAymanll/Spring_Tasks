package com.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "teacher")
public class Teacher {

    // ─────────────────────────────────────────────
    // PRIMARY KEY
    // ─────────────────────────────────────────────
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    // ─────────────────────────────────────────────
    // NAME — max size 50
    // ─────────────────────────────────────────────
    @Column(name = "name", length = 50, nullable = false)
    @Size(max = 50, message = "Name must not exceed 50 characters")
    @NotBlank(message = "Name is required")
    private String name;

    // ─────────────────────────────────────────────
    // AGE — between 15 and 20
    // ─────────────────────────────────────────────
    @Column(name = "age", nullable = false)
    @Min(value = 15, message = "Age must be at least 15")
    @Max(value = 20, message = "Age must not exceed 20")
    private int age;

    // ─────────────────────────────────────────────
    // ADDRESS — unique
    // ─────────────────────────────────────────────
    @Column(name = "address", unique = true, nullable = false)
    @NotBlank(message = "Address is required")
    private String address;

    // ─────────────────────────────────────────────
    // Constructors
    // ─────────────────────────────────────────────
    public Teacher() {}

    public Teacher(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    // ─────────────────────────────────────────────
    // Getters & Setters
    // ─────────────────────────────────────────────
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // ─────────────────────────────────────────────
    // toString
    // ─────────────────────────────────────────────
    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", address='" + address + '\'' +
                '}';
    }
}
