package org.example.Controller;

import org.example.Model.Student;
import org.example.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<String> CreateStudent(@RequestBody Student student){
        studentService.CreateStudent(student);

        return ResponseEntity.ok("Done");
    }

    @GetMapping
    public ResponseEntity<List<Student>> GetAllStudents(){
        List<Student> studentList = studentService.GetAllStudents();

        return ResponseEntity.ok(studentList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> GetStudent(@PathVariable Long id){
      Student student =  studentService.FindById(id);

        return ResponseEntity.ok(student);
    }

    @DeleteMapping
    public ResponseEntity<String> DeleteStudent(@RequestParam Long id){
        studentService.deleteStudent(id);

        return ResponseEntity.ok("Student Deleted Successfuly");
    }


}
