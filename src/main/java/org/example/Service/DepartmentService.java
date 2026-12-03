package org.example.Service;

import org.example.Model.Department;
import org.example.Repository.DepartmentRepository;
import org.example.Repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final StudentRepository studentRepository;

    public DepartmentService(DepartmentRepository departmentRepository, StudentRepository studentRepository){
        this.departmentRepository = departmentRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void CreateDepartment(Department department) {
        departmentRepository.save(department);
    }

    @Transactional(readOnly = true)
    public Department FindById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    @Transactional(readOnly = true)
    public List<Department> findAll() {
        return departmentRepository.findAll();
    }



    @Transactional
    public void deleteById(Long id) {
        departmentRepository.deleteById(id);

    }
}
