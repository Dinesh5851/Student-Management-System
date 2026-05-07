package com.dinesh.student_management_system.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dinesh.student_management_system.entity.Student;
import com.dinesh.student_management_system.repository.StudentRepository;

	@Service
	public class StudentService {

	    @Autowired
	    private StudentRepository studentRepository;

	    // ── Get all students ──
	    public List<Student> getAllStudents() {
	        return studentRepository.findAll();
	    }

	    // ── Get student by ID ──
	    public Student getStudentById(Long id) {
	        Optional<Student> student = studentRepository.findById(id);
	        if (student.isPresent()) {
	            return student.get();
	        } else {
	            throw new RuntimeException("Student not found with ID: " + id);
	        }
	    }

	    // ── Add new student ──
	    public Student addStudent(Student student) {
	        return studentRepository.save(student);
	    }

	    // ── Update existing student ──
	    public Student updateStudent(Long id, Student updatedData) {
	        Student existingStudent = getStudentById(id);

	        existingStudent.setName(updatedData.getName());
	        existingStudent.setEmail(updatedData.getEmail());
	        existingStudent.setCourse(updatedData.getCourse());
	        existingStudent.setMarks(updatedData.getMarks());

	        return studentRepository.save(existingStudent);
	    }

	    // ── Delete student by ID ──
	    public String deleteStudent(Long id) {
	        Student student = getStudentById(id);
	        studentRepository.deleteById(id);
	        return "Student '" + student.getName() + "' deleted successfully.";
	    }

	    // ── Get students by course ──
	    public List<Student> getStudentsByCourse(String course) {
	        return studentRepository.findByCourse(course);
	    }

	    // ── Search students by name keyword ──
	    public List<Student> searchByName(String keyword) {
	        return studentRepository.findByNameContainingIgnoreCase(keyword);
	    }

	    // ── Get students with marks above a value ──
	    public List<Student> getTopStudents(Double minMarks) {
	        return studentRepository.findByMarksGreaterThan(minMarks);
	    }

	    // ── Get total student count ──
	    public long getTotalCount() {
	        return studentRepository.count();
	    }
	}

