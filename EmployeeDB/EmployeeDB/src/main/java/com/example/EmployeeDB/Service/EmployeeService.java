package com.example.EmployeeDB.Service;

import com.example.EmployeeDB.DTOS.DTOSEmployeeReq;
import com.example.EmployeeDB.DTOS.DTOSEmployeeRes;

import java.util.List;

public interface EmployeeService {
    public DTOSEmployeeRes create(DTOSEmployeeReq dtosEmployeeReq);
    public List<DTOSEmployeeRes> get();
}
