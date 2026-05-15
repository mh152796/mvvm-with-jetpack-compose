package com.example.learnjatpackcompose.data.repository

import com.example.learnjatpackcompose.data.local.dao.EmployeeDao
import com.example.learnjatpackcompose.data.mapper.toDomainModels
import com.example.learnjatpackcompose.data.mapper.toEntities
import com.example.learnjatpackcompose.data.mapper.toEntity
import com.example.learnjatpackcompose.domain.model.Employee
import com.example.learnjatpackcompose.domain.repository.EmployeeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class EmployeeRepositoryImpl(
    private val employeeDao: EmployeeDao
) : EmployeeRepository{

    override fun getEmployees(): Flow<List<Employee>> {
        return employeeDao.getAllEmployees().map { it.toDomainModels() }
    }

    override suspend fun insertEmployee(employee: Employee) {
        employeeDao.insertEmployee(employee.toEntity())
    }

    override suspend fun insertAllEmployees(employees: List<Employee>) {
        employeeDao.insertAllEmployees(employees.toEntities())
    }


}