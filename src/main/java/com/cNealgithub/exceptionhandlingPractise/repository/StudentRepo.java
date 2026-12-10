package com.cNealgithub.exceptionhandlingPractise.repository;

import com.cNealgithub.exceptionhandlingPractise.dto.StudentResponseDto;
import com.cNealgithub.exceptionhandlingPractise.entity.Student;
import jakarta.validation.constraints.Email;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepo extends JpaRepository<Student, Long> {
    boolean existsByEmail(String email);
    List<Student> findAllByCourseContainingIgnoreCase(String course, Pageable pageable);

    Optional<Student> findByRollNo(int rollNo);
}
