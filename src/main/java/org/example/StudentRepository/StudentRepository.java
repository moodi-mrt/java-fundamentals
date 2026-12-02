package org.example.StudentRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.Entity.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    @PersistenceContext
private EntityManager entityManager;

public StudentRepository(EntityManager entityManager){
    this.entityManager = entityManager;
}


    public void save(Student student) {
    entityManager.persist(student);

    }
}
