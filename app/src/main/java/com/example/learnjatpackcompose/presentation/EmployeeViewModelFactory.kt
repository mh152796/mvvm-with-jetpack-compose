package com.example.learnjatpackcompose.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.learnjatpackcompose.domain.usecase.GetAllEmployeesUseCase
import com.example.learnjatpackcompose.domain.usecase.InsertEmployeeUseCase
import com.example.learnjatpackcompose.domain.usecase.InsertSampleEmployeesUseCase

class EmployeeViewModelFactory (
    private val getAllEmployeesUseCase: GetAllEmployeesUseCase,
    private val insertEmployeeUseCase: InsertEmployeeUseCase,
    private val insertSampleEmployeesUseCase: InsertSampleEmployeesUseCase
): ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EmployeeViewModel::class.java)) {
            return EmployeeViewModel(
                getAllEmployeesUseCase,
                insertEmployeeUseCase,
                insertSampleEmployeesUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}