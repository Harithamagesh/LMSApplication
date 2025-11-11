package com.lms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lms.model.Instructor;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long>{
	
	Instructor findByUserName(String userName);


}
