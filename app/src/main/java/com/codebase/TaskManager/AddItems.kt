package com.codebase.TaskManager

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddItems(){
    var taskName by remember { mutableStateOf("") }
    var taskDescription by remember { mutableStateOf("") }
    TextField(value = taskName, onValueChange = { taskName = it })
    Spacer(modifier = Modifier.height(16.dp))
    TextField(value = taskDescription, onValueChange = { taskDescription = it })

}