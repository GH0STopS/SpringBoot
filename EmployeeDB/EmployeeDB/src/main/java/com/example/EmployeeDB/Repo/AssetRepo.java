package com.example.EmployeeDB.Repo;


import com.example.EmployeeDB.Model.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssetRepo extends JpaRepository<Asset,Long> {
}
