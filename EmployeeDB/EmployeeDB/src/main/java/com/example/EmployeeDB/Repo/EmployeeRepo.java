package com.example.EmployeeDB.Repo;

import com.example.EmployeeDB.Model.Dept;
import com.example.EmployeeDB.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long> {
    Optional<Employee> findByUserName(String userName);
}
