package com.cNealgithub.exceptionhandlingPractise.service;

import com.cNealgithub.exceptionhandlingPractise.dto.StudentRequestDto;
import com.cNealgithub.exceptionhandlingPractise.dto.StudentResponseDto;
import com.cNealgithub.exceptionhandlingPractise.entity.Student;
import com.cNealgithub.exceptionhandlingPractise.exceptions.RecordNotFoundException;
import com.cNealgithub.exceptionhandlingPractise.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CachedStudentService {

    private final StudentRepo studentRepo;
    private final ModelMapper modelMapper;

    @Cacheable(value = "students", key = "#id")
    public StudentResponseDto getStudentById(long id){
        log.info("Starting caching implemented method");
        Student requestedStudent = studentRepo.findById(id)
                .orElseThrow(() -> new RecordNotFoundException("StudentNot Found with id: " + id));
        return modelMapper.map(requestedStudent, StudentResponseDto.class);
    }
    @Cacheable(value = "students-list",
            key = "#page + ':' + #size + ':' + #sortBy")
    public List<StudentResponseDto> getAllStudentsPage(int page, int size, String sortBy) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return studentRepo.findAll(pageRequest).getContent()
                .stream().map(s -> modelMapper.map(s, StudentResponseDto.class)).toList();
    }
    @Cacheable(value = "studentByCourse-list",
            key = "#course.toLowerCase() + ':' + #page + ':' + #size + ':' + #sortBy")
    public List<StudentResponseDto> getAllStudentsByCourse(String course, int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return studentRepo.findAllByCourseContainingIgnoreCase(course, pageable)
                .stream().map(s -> modelMapper.map(s, StudentResponseDto.class)).toList();
    }
    @Cacheable(value = "students-by-roll", key = "#rollNo")
    public StudentResponseDto getStudentByRollNo(int rollNo){
        Student queriedStudent = studentRepo.findByRollNo(rollNo)
                .orElseThrow(() -> new RecordNotFoundException("Student Not found with Roll No: " + rollNo));
        return modelMapper.map(queriedStudent, StudentResponseDto.class);
    }
}
