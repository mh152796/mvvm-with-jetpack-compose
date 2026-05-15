package com.example.learnjatpackcompose.presentation

import com.example.learnjatpackcompose.domain.model.Employee

sealed interface EmployeeUiState {
    data object Loading : EmployeeUiState

    data class Success(
    val employees: List<Employee>,
    val isLoading: Boolean = false
    ) : EmployeeUiState

    data class Error(val errorMessage: String) : EmployeeUiState
}