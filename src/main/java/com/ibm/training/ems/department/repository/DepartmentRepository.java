package com.ibm.training.ems.department.repository;

import com.ibm.training.ems.department.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Data access layer for Department — owned by the Repository Engineer on Team Department.
 *
 * Spring Data JPA implements this interface for you at runtime — no method
 * bodies needed for standard CRUD (save, findById, findAll, deleteById, etc.).
 *
 * TODO (Lab): Add a finder method `Department findByName(String name);`
 */
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    // Add your custom finder method here.

}
