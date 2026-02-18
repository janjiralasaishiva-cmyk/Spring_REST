package com.example.RESTAPIExample.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class StudentDto {
    private long id;
    private String name;
    private String email;
    
}
