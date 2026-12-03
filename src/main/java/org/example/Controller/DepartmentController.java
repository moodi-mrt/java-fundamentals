package org.example.Controller;

import org.example.Model.Department;
import org.example.Service.DepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/Department")
public class DepartmentController
{

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService){
        this.departmentService = departmentService;
    }

    @PostMapping
    public ResponseEntity<String> CreateDepartment(@RequestBody Department department){
        departmentService.CreateDepartment(department);

        return ResponseEntity.ok("DepartmentCreated successfully");
    }

    @GetMapping("{id}")
    public ResponseEntity<Department> GetDepartment(@RequestParam Long id){
        return ResponseEntity.ok(departmentService.FindById(id));
    }

    @GetMapping
    public ResponseEntity<List<Department>> GetAllDepartments(){
        List<Department> departmentList = departmentService.findAll();

        return ResponseEntity.ok(departmentList);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<String> DeleteDepartment(@RequestParam Long id){
        departmentService.deleteById(id);
        return ResponseEntity.ok("Department Deleted successfuly");
    }

}
