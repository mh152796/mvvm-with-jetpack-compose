package com.example.learnjatpackcompose.domain.usecase

import com.example.learnjatpackcompose.domain.model.Employee
import com.example.learnjatpackcompose.domain.repository.EmployeeRepository

class InsertEmployeeUseCase(private val repository: EmployeeRepository) {
    suspend operator fun invoke(employee: Employee) {
        repository.insertEmployee(employee)
    }

}