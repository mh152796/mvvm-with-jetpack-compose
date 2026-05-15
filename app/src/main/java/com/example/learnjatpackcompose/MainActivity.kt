package com.example.learnjatpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.learnjatpackcompose.di.EmployeeContainer
import com.example.learnjatpackcompose.presentation.EmployeeViewModel
import com.example.learnjatpackcompose.presentation.EmployeeViewModelFactory
import com.example.learnjatpackcompose.ui.theme.EmployeeScreen
import com.example.learnjatpackcompose.ui.theme.LearnJatpackComposeTheme

class MainActivity : ComponentActivity() {
    private lateinit var employeeContainer: EmployeeContainer
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        employeeContainer = EmployeeContainer(applicationContext)
        setContent {
            LearnJatpackComposeTheme(false, dynamicColor = true) {
                val viewModel: EmployeeViewModel = viewModel (
                    factory = EmployeeViewModelFactory(
                        employeeContainer.getAllEmployeesUseCase,
                        employeeContainer.insertEmployeeUseCase,
                        employeeContainer.insertSampleEmployeesUseCase
                    )
                )
                EmployeeScreen(viewModel)
            }
        }
    }
}


