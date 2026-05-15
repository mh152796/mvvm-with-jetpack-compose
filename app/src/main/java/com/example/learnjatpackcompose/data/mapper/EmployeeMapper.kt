package com.example.learnjatpackcompose.data.mapper

import com.example.learnjatpackcompose.data.local.entity.EmployeeEntity
import com.example.learnjatpackcompose.domain.model.Employee



fun EmployeeEntity.toDomainModel(): Employee {
    return Employee(
        id = id,
        name = name,
        designation = designation,
        department = department
    )
}


fun Employee.toEntity(): EmployeeEntity {
    return EmployeeEntity(
        id = id,
        name = name,
        designation = designation,
        department = department
    )
}

fun List<EmployeeEntity>.toDomainModels(): List<Employee> {
    return this.map { it.toDomainModel() }
}

fun List<Employee>.toEntities(): List<EmployeeEntity> {
    return this.map { it.toEntity() }
}