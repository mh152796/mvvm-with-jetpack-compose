package com.example.learnjatpackcompose.di

import android.content.Context
import com.example.learnjatpackcompose.data.local.database.EmployeeDatabase
import com.example.learnjatpackcompose.data.repository.EmployeeRepositoryImpl
import com.example.learnjatpackcompose.domain.repository.EmployeeRepository
import com.example.learnjatpackcompose.domain.usecase.GetAllEmployeesUseCase
import com.example.learnjatpackcompose.domain.usecase.InsertEmployeeUseCase
import com.example.learnjatpackcompose.domain.usecase.InsertSampleEmployeesUseCase

class EmployeeContainer (context: Context){
    private val database = EmployeeDatabase.getDatabase(context)
    private val  employeeDao = database.employeeDao()

    val repository: EmployeeRepository = EmployeeRepositoryImpl(employeeDao)

    val getAllEmployeesUseCase = GetAllEmployeesUseCase(repository)
    val insertEmployeeUseCase = InsertEmployeeUseCase(repository)
    val insertSampleEmployeesUseCase = InsertSampleEmployeesUseCase(repository)


}