package com.example.learnjatpackcompose.domain.usecase

import com.example.learnjatpackcompose.domain.model.Employee
import com.example.learnjatpackcompose.domain.repository.EmployeeRepository
import kotlinx.coroutines.flow.Flow

class GetAllEmployeesUseCase(private  val repository: EmployeeRepository){
    operator fun invoke(): Flow<List<Employee>> {
        return repository.getEmployees()
    }
}