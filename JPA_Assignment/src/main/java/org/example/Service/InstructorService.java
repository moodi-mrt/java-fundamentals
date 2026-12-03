package org.example.Service;

import org.example.Model.Instructor;
import org.example.Repository.InstructorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorService {
    private InstructorRepository instructorRepository;
    public InstructorService(InstructorRepository instructorRepository){
        this.instructorRepository = instructorRepository;

    }
    @Transactional
    public void CreateInstructor(Instructor instructor) {
        instructorRepository.save(instructor);
    }

@Transactional
    public Optional<Instructor> findById(Long id) {
        return instructorRepository.findById(id);
    }
@Transactional
    public List<Instructor> findAll() {
        List<Instructor> instructorList = instructorRepository.findAll();
        return instructorList;
    }

    @Transactional
    public void InstructorService(Long id){
         instructorRepository.deleteById(id);

    }
}
