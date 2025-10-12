package com.example.EmployeeDB.Service;

import com.example.EmployeeDB.DTOS.DTOSProjectRes;

import java.util.List;

public interface ProjectService {
    DTOSProjectRes create(DTOSProjectRes req);
    List<DTOSProjectRes> get();
}
