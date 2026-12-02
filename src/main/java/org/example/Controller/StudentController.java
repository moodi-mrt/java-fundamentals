package org.example.Controller;


import org.example.Entity.Student;
import org.example.StudentService.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<String> CreateStudent(@RequestBody Student student, @RequestParam Long id){
        studentService.CreateStudent(student, id);

        return ResponseEntity.ok("Done");
    }

    @PostMapping
    public ResponseEntity<String> CreateStudent(Student student, String departmentName){
        studentService.CreateStudent(student, departmentName);

        return ResponseEntity.ok("Done");
    }
}
