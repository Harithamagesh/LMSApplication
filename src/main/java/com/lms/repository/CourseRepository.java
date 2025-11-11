package com.lms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lms.model.Course;
import com.lms.model.Instructor;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long>{
	
	List<Course> findByInstructor(Instructor instructor);


}
