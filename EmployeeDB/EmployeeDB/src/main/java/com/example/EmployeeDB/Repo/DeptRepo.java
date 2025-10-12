package com.example.EmployeeDB.Repo;

import com.example.EmployeeDB.Model.Dept;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DeptRepo extends JpaRepository<Dept,Long> {
    @Query(value = "SELECT * FROM department WHERE dept_name = ?1", nativeQuery = true)
    Optional<Dept> findByDeptName(String dept_name);
}
