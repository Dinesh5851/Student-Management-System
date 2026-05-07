package com.dinesh.student_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.dinesh.student_management_system.entity.Student;

	@Repository
	public interface StudentRepository extends JpaRepository<Student, Long> {

	    // Find all students by course name
	    List<Student> findByCourse(String course);

	    // Find students whose name contains a keyword (case-insensitive)
	    List<Student> findByNameContainingIgnoreCase(String name);

	    // Find students by email
	    Student findByEmail(String email);

	    // Find students whose marks are greater than given value
	    List<Student> findByMarksGreaterThan(Double marks);

	    // Custom JPQL query — find students by course and minimum marks
	    @Query("SELECT s FROM Student s WHERE s.course = :course AND s.marks >= :marks")
	    List<Student> findByCourseAndMinMarks(
	        @Param("course") String course,
	        @Param("marks") Double marks
	    );
	}

