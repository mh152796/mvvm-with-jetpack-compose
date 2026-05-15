package com.example.learnjatpackcompose.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.learnjatpackcompose.domain.usecase.GetAllEmployeesUseCase
import com.example.learnjatpackcompose.domain.usecase.InsertEmployeeUseCase
import com.example.learnjatpackcompose.domain.usecase.InsertSampleEmployeesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class EmployeeViewModel(
    private val getAllEmployeesUseCase: GetAllEmployeesUseCase,
    private val insertEmployeeUseCase: InsertEmployeeUseCase,
    private val insertSampleEmployeesUseCase: InsertSampleEmployeesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<EmployeeUiState>(EmployeeUiState.Loading)
    val uiState: StateFlow<EmployeeUiState> = _uiState.asStateFlow()

    init {
        loadEmployees()
    }

    private fun loadEmployees() {
        viewModelScope.launch {
            getAllEmployeesUseCase()
                .catch { exception ->
                    _uiState.value = EmployeeUiState.Error(
                        exception.message ?: "Unknown error"
                    )
                }
                .collect { employees ->
                    _uiState.value = EmployeeUiState.Success(employees)
                }
        }
    }

    fun insertEmployees() {
        viewModelScope.launch {
            try {
                val currentState = _uiState.value

                if (currentState is EmployeeUiState.Success) {
                    _uiState.value = currentState.copy(isLoading = true)
                }

                insertSampleEmployeesUseCase()

            } catch (e: Exception) {
                _uiState.value = EmployeeUiState.Error(
                    "Failed to insert employees ${e.message}"
                )
            }
        }
    }
}