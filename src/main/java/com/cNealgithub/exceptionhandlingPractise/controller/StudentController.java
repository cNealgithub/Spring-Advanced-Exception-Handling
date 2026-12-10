package com.cNealgithub.exceptionhandlingPractise.controller;

import com.cNealgithub.exceptionhandlingPractise.dto.StudentRequestDto;
import com.cNealgithub.exceptionhandlingPractise.dto.StudentResponseDto;
import com.cNealgithub.exceptionhandlingPractise.service.CachedStudentService;
import com.cNealgithub.exceptionhandlingPractise.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;
    private final CachedStudentService cachedStudentService;

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@Valid @RequestBody StudentRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createNewStudent(requestDto));
    }
    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> studentsList(@RequestParam(name = "page", defaultValue = "0") int page,
                                                                 @RequestParam(name = "size", defaultValue = "10") int size,
                                                                 @RequestParam(required = false, name = "sortBy", defaultValue = "studentId") String sortBy) {
        return ResponseEntity.ok(cachedStudentService.getAllStudentsPage(page, size, sortBy));
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable("id") long studentId) {
        return ResponseEntity.ok(cachedStudentService.getStudentById(studentId));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable("id") long studentId) {
        service.deleteStudent(studentId);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/course/{course}")
    public ResponseEntity<List<StudentResponseDto>> allStudentsByCourse(@PathVariable("course") String course,
                                                                        @RequestParam(name = "page", defaultValue = "0") int page,
                                                                        @RequestParam(name = "size", defaultValue = "10") int size,
                                                                        @RequestParam(name = "sortBy", defaultValue = "studentId") String sortBy){
        return ResponseEntity.ok(cachedStudentService.getAllStudentsByCourse(course, page, size, sortBy));
    }
    @GetMapping("/rollNo/{rollNo}")
    public ResponseEntity<StudentResponseDto> allStudentsByRollNo(@PathVariable("rollNo") int rollNo){
        return ResponseEntity.ok(cachedStudentService.getStudentByRollNo(rollNo));
    }
}
