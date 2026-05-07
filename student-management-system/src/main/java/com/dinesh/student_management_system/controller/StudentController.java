package com.dinesh.student_management_system.controller;



	import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dinesh.student_management_system.entity.Student;
import com.dinesh.student_management_system.service.StudentService;

	@RestController
	@RequestMapping("/api/students")
	@CrossOrigin(origins = "*")
	public class StudentController {

	    @Autowired
	    private StudentService studentService;

	    // ── GET all students ──
	    // URL: GET http://localhost:8080/api/students
	    @GetMapping
	    public ResponseEntity<List<Student>> getAllStudents() {
	        List<Student> students = studentService.getAllStudents();
	        return new ResponseEntity<>(students, HttpStatus.OK);
	    }

	    // ── GET student by ID ──
	    // URL: GET http://localhost:8080/api/students/1
	    @GetMapping("/{id}")
	    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
	        Student student = studentService.getStudentById(id);
	        return new ResponseEntity<>(student, HttpStatus.OK);
	    }

	    // ── POST add new student ──
	    // URL: POST http://localhost:8080/api/students
	    // Body: { "name":"Dinesh", "email":"dinesh@gmail.com", "course":"MCA", "marks":88.5 }
	    @PostMapping
	    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
	        Student saved = studentService.addStudent(student);
	        return new ResponseEntity<>(saved, HttpStatus.CREATED);
	    }

	    // ── PUT update student ──
	    // URL: PUT http://localhost:8080/api/students/1
	    // Body: { "name":"Dinesh T", "email":"dinesh@gmail.com", "course":"MCA", "marks":92.0 }
	    @PutMapping("/{id}")
	    public ResponseEntity<Student> updateStudent(
	            @PathVariable Long id,
	            @RequestBody Student student) {
	        Student updated = studentService.updateStudent(id, student);
	        return new ResponseEntity<>(updated, HttpStatus.OK);
	    }

	    // ── DELETE student ──
	    // URL: DELETE http://localhost:8080/api/students/1
	    @DeleteMapping("/{id}")
	    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
	        String message = studentService.deleteStudent(id);
	        return new ResponseEntity<>(message, HttpStatus.OK);
	    }

	    // ── GET students by course ──
	    // URL: GET http://localhost:8080/api/students/course/MCA
	    @GetMapping("/course/{course}")
	    public ResponseEntity<List<Student>> getStudentsByCourse(
	            @PathVariable String course) {
	        List<Student> students = studentService.getStudentsByCourse(course);
	        return new ResponseEntity<>(students, HttpStatus.OK);
	    }

	    // ── GET search by name ──
	    // URL: GET http://localhost:8080/api/students/search?name=dinesh
	    @GetMapping("/search")
	    public ResponseEntity<List<Student>> searchByName(
	            @RequestParam String name) {
	        List<Student> students = studentService.searchByName(name);
	        return new ResponseEntity<>(students, HttpStatus.OK);
	    }

	    // ── GET top students by marks ──
	    // URL: GET http://localhost:8080/api/students/top?marks=80
	    @GetMapping("/top")
	    public ResponseEntity<List<Student>> getTopStudents(
	            @RequestParam Double marks) {
	        List<Student> students = studentService.getTopStudents(marks);
	        return new ResponseEntity<>(students, HttpStatus.OK);
	    }

	    // ── GET total student count ──
	    // URL: GET http://localhost:8080/api/students/count
	    @GetMapping("/count")
	    public ResponseEntity<Long> getTotalCount() {
	        long count = studentService.getTotalCount();
	        return new ResponseEntity<>(count, HttpStatus.OK);
	    }
	}

