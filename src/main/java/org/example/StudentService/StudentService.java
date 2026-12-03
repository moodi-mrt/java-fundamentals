package org.example.StudentService;


import jakarta.transaction.Transactional;
import org.example.Entity.Department;
import org.example.Entity.Student;
import org.example.StudentRepository.DepartmentRepository;
import org.example.StudentRepository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    private DepartmentRepository departmentRepository;

    public StudentService(StudentRepository studentRepository, DepartmentRepository departmentRepository)
    {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }

    @Transactional
    public void CreateStudent(Student student, Long id){
        Department department = departmentRepository.getDepartmentById(id);
        student.setDepartment(department);
        department.getStudentList().add(student);

        studentRepository.save(student);

    }

    @Transactional
    public void CreateStudent(Student student, String departmentName){
        Department department = new Department();
        department.setName(departmentName);

        department.getStudentList().add(student);

        studentRepository.save(student);
        departmentRepository.save(department);

    }

}
