package com.example.EmployeeDB.Controller;


import com.example.EmployeeDB.DTOS.DTOSEmployeeReq;
import com.example.EmployeeDB.DTOS.DTOSEmployeeRes;
import com.example.EmployeeDB.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/addEmp")
    public ResponseEntity<DTOSEmployeeRes> createEmp(@RequestBody DTOSEmployeeReq dtosEmployeeReq){
        return ResponseEntity.status(201).body(employeeService.create(dtosEmployeeReq));
    }

    @GetMapping("/getEmps")
    public ResponseEntity<List<DTOSEmployeeRes>> getAll(){
        return ResponseEntity.status(200).body(employeeService.get());
    }
}
