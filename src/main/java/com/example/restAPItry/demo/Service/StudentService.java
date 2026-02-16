package com.example.restAPItry.demo.Service;

import com.example.restAPItry.demo.Entity.Student;
import com.example.restAPItry.demo.Repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Optional<Student> findById(Long id){
        return studentRepository.findById(id);
    }

    public String deleteById(Long id){
        Optional<Student> existingStudent = studentRepository.findById(id);
        if(existingStudent.isPresent()){
            studentRepository.deleteById(id);
            return "Student Information with this "+id+" has been deleted successfully";
        }
        return "No student with "+id+" id in table";
    }

    public Student createStudent(Student s){
        return studentRepository.save(s);
    }

    public Student updateStudent(Long id , Student s){
        Optional<Student> existingStudent = studentRepository.findById(id);
        if(existingStudent.isPresent()){
            Student updatedStudent = (Student) existingStudent.get();
            updatedStudent.setFirstName(s.getFirstName());
            updatedStudent.setLastName(s.getLastName());
            updatedStudent.setEmail(s.getEmail());
            return studentRepository.save(updatedStudent);
        }
        return null;
    }
}
