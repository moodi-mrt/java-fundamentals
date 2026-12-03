package org.example.Service;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import org.example.Model.Student;
import org.example.Repository.DepartmentRepository;
import org.example.Repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    public StudentService(StudentRepository studentRepository, DepartmentRepository departmentRepository){
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }

    @Transactional
    public Student CreateStudent(Student student) {
       return studentRepository.save(student);
        
    }

    @Transactional(readOnly = true)
    public List<Student> GetAllStudents() {
      return studentRepository.findAll();
    }

    @Transactional
    public Student FindById(Long id) {
     return  studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));

    }

    @Transactional
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
        return;
    }
}
