package com.example.EmployeeDB.Repo;

import com.example.EmployeeDB.Model.Dept;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeptRepo extends JpaRepository<Dept,Long> {
}
