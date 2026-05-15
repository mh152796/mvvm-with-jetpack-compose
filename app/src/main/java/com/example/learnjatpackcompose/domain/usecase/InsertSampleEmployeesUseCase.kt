package com.example.learnjatpackcompose.domain.usecase

import com.example.learnjatpackcompose.domain.model.Employee
import com.example.learnjatpackcompose.domain.repository.EmployeeRepository

class InsertSampleEmployeesUseCase (private val repository: EmployeeRepository){
    suspend operator fun invoke() {
        val employees = listOf(
            Employee(1, "John Doe", "Manager", "HR"),
            Employee(2, "Jane Smith", "Developer", "IT"),
            Employee(3, "Bob Johnson", "Designer", "Design"),
            Employee(4, "Alice Brown", "Analyst", "Finance"),
            Employee(5, "Charlie White", "Developer", "IT"),
            Employee(6, "Eva Green", "Designer", "Design"),
            Employee(7, "David Black", "Analyst", "Finance"),
            Employee(8, "Grace Gray", "Developer", "IT"),
        )
        repository.insertAllEmployees(employees)

    }
}