package com.dataengineering.app.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.dataengineering.app.repository.EmployeeFileRepository;
import com.dataengineering.app.entity.EmployeeFile;

@Service
public class EmployeeService {

    private final EmployeeFileRepository repository;

    public EmployeeService(EmployeeFileRepository repository) {
        this.repository = repository;
    }

    public EmployeeFile saveFile(String fileName) {

        EmployeeFile file = 
                new EmployeeFile(fileName, LocalDateTime.now(), "UPLOADED");

        return repository.save(file);
    }
    
}
