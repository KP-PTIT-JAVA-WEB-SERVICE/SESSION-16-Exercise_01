package com.ptit.exercise_01.service;

import com.ptit.exercise_01.entity.Employee;
import com.ptit.exercise_01.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository  employeeRepository;

    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }
}
