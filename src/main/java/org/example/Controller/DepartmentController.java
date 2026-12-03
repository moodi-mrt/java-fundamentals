package org.example.Controller;


import org.example.Entity.Department;
import org.example.Entity.Student;
import org.example.StudentService.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/Department")
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService){
        this.departmentService = departmentService;
    }

    @PostMapping
    public ResponseEntity<String> CreateDepartment(@RequestBody Department department){
        this.departmentService.CreateDepartment(department);

        return ResponseEntity.ok("Done");
    }

    @PostMapping("/withStudents")
    public ResponseEntity<String> CreateDepartment(@RequestBody Department department, @RequestParam String studentName){
        this.departmentService.CreateDepartment(department, studentName);

        return ResponseEntity.ok("Done");
    }


}
