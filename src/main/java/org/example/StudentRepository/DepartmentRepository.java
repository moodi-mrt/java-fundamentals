package org.example.StudentRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PrePersist;
import org.example.Entity.Department;
import org.springframework.stereotype.Repository;

@Repository
public class DepartmentRepository {
    @PersistenceContext
    private EntityManager entityManager;

    public DepartmentRepository(EntityManager entityManager){
        this.entityManager = entityManager;
    }

    public void save(Department department) {
        entityManager.persist(department);
        
    }

    public Department getDepartmentById(Long id) {
        return entityManager.find(Department.class, id);


    }
}
