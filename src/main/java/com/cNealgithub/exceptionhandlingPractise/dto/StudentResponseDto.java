package com.cNealgithub.exceptionhandlingPractise.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class StudentResponseDto implements Serializable {

    private long studentId;
    private String firstName;
    private String lastName;
    private int rollNo;
    private String email;
    private String course;
}
