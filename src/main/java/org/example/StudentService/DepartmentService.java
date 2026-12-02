package org.example.StudentService;

import jakarta.transaction.Transactional;
import org.example.Entity.Department;
import org.example.Entity.Student;
import org.example.StudentRepository.DepartmentRepository;
import org.example.StudentRepository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    private DepartmentRepository departmentRepository;
    private StudentRepository studentRepository;

    public DepartmentService(DepartmentRepository departmentRepository, StudentRepository studentRepository){
        this.departmentRepository = departmentRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void CreateDepartment(Department department){
        departmentRepository.save(department);
    }

    @Transactional
    public void CreateDepartment(Department department, String studentName){

        Student student = new Student();

        student.setName(studentName);
        student.setDepartment(department);

        department.getStudentList().add(student);

        studentRepository.save(student);
        departmentRepository.save(department);

    }
}
