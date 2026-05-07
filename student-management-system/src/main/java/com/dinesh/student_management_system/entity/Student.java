package com.dinesh.student_management_system.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "name", nullable = false)
	    private String name;

	    @Column(name = "email", nullable = false, unique = true)
	    private String email;

	    @Column(name = "course")
	    private String course;

	    @Column(name = "marks")
	    private Double marks;

	    // ── Default Constructor ──
	    public Student() {}

	    // ── Parameterized Constructor ──
	    public Student(String name, String email, String course, Double marks) {
	        this.name   = name;
	        this.email  = email;
	        this.course = course;
	        this.marks  = marks;
	    }

	    // ── Getters ──
	    public Long getId()       { return id; }
	    public String getName()   { return name; }
	    public String getEmail()  { return email; }
	    public String getCourse() { return course; }
	    public Double getMarks()  { return marks; }

	    // ── Setters ──
	    public void setId(Long id)          { this.id = id; }
	    public void setName(String name)    { this.name = name; }
	    public void setEmail(String email)  { this.email = email; }
	    public void setCourse(String course){ this.course = course; }
	    public void setMarks(Double marks)  { this.marks = marks; }

	    // ── toString (useful for debugging) ──
	    @Override
	    public String toString() {
	        return "Student{" +
	               "id=" + id +
	               ", name='" + name + '\'' +
	               ", email='" + email + '\'' +
	               ", course='" + course + '\'' +
	               ", marks=" + marks +
	               '}';
	    }
	}
