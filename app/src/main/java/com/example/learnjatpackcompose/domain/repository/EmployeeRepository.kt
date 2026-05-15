package com.example.learnjatpackcompose.domain.repository

import com.example.learnjatpackcompose.domain.model.Employee
import kotlinx.coroutines.flow.Flow

interface EmployeeRepository {
    fun getEmployees(): Flow<List<Employee>>
    suspend fun insertEmployee(employee: Employee)
    suspend fun insertAllEmployees(employees: List<Employee>)
}