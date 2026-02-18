package com.example.RESTAPIExample.service;

import com.example.RESTAPIExample.dto.AddStudentRequestDto;
import com.example.RESTAPIExample.dto.StudentDto;
import com.example.RESTAPIExample.entity.Student;
import com.example.RESTAPIExample.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{

    private final StudentRepository studentRepository;

    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents(){
        List<Student> students = studentRepository.findAll();
        return students
                .stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id){
        Student student =  studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with Id: "+ id));
        StudentDto studentDto = modelMapper.map(student, StudentDto.class);
        return studentDto;
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto, Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id){
        if(!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student does not exists by id: " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto){
        Student student =  studentRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with Id: "+ id));
        modelMapper.map(addStudentRequestDto, student);
        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student =  studentRepository
                .findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with Id: "+ id));
        updates.forEach((field, value) -> {
            switch (field){
                case "name" :
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default: throw new IllegalArgumentException("Field not supported");
            }
        });
        Student savedstudent = studentRepository.save(student);
        return modelMapper.map(savedstudent, StudentDto.class);
    }

}
