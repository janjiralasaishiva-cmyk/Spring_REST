package com.example.RESTAPIExample.service;

import com.example.RESTAPIExample.dto.AddStudentRequestDto;
import com.example.RESTAPIExample.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {

    public List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
