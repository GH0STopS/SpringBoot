package com.example.EmployeeDB.Controller;


import com.example.EmployeeDB.DTOS.DTOSDeptReq;
import com.example.EmployeeDB.DTOS.DTOSDeptRes;
import com.example.EmployeeDB.Service.DeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dept")
public class DeptController {
    @Autowired
    private DeptService deptService;

    @PostMapping("/create")
    public ResponseEntity<DTOSDeptRes> create(@RequestBody DTOSDeptReq dtosDeptReq){
        return ResponseEntity.status(201).body(deptService.create(dtosDeptReq));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<DTOSDeptRes>> get(){
        return ResponseEntity.status(200).body(deptService.get());
    }

}
