package com.example.EmployeeDB.ServiceImplementation;

import com.example.EmployeeDB.DTOS.DTOSProjectRes;
import com.example.EmployeeDB.Model.Project;
import com.example.EmployeeDB.Repo.ProjectRepo;
import com.example.EmployeeDB.Service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

public class ProjectServiceImple implements ProjectService {

    @Autowired
    private ProjectRepo projectRepo;

    @Override
    public DTOSProjectRes create(DTOSProjectRes req) {
        Project project = Project.builder()
                .projectName(req.getProjectName())
                .projectDesc(req.getProjectDesc())
                .build();
        Project saveProject = projectRepo.save(project);

        return DTOSProjectRes.builder()
                .id(saveProject.getId())
                .projectName(saveProject.getProjectName())
                .projectDesc(saveProject.getProjectDesc())
                .build();
    }

    @Override
    public List<DTOSProjectRes> get() {
        List<Project> projects = projectRepo.findAll();
        return projects.stream().map(e->{
            return DTOSProjectRes.builder()
                    .projectDesc(e.getProjectDesc())
                    .id(e.getId())
                    .projectName(e.getProjectName())
                    .build();
        }).collect(Collectors.toList());
    }
}
