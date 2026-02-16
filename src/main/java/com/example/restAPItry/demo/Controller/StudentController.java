package com.example.restAPItry.demo.Controller;

import com.example.restAPItry.demo.Entity.Student;
import com.example.restAPItry.demo.Service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/controller")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

//    Constructor Injection - could be used instead of @RequiredArgsConstructor
//    public StudentController(StudentService studentService) {
//        this.studentService = studentService;
//    }

    @GetMapping("/allStudent")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/studentId/{id}")
    public Student getStudentById(@PathVariable Long id){
        if(studentService.findById(id).isPresent()){
            return (Student) studentService.findById(id).get();
        }
        return null;
    }

    @DeleteMapping("/deleteById/{id}")
    public String deleteStudentById(@PathVariable Long id){
        return studentService.deleteById(id);
    }

    @PostMapping("/createStudent")
    public Student createStudent(@RequestBody Student s){
        return studentService.createStudent(s);
    }

    @PutMapping("/updateStudentById/{id}")
    public Student updateStudent(@PathVariable Long id , @RequestBody Student s){
        Student updatedStudent = studentService.updateStudent(id , s);
        return updatedStudent;
    }
}
