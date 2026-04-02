package com.codebase.TaskManager

import android.R.attr.onClick
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun TaskDetails(NavigateToAddItems: () -> Unit, navcontroller: NavController) {
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(top = 30.dp)) {
        Text("Welcome To Task Manger")

        FloatingActionButton(
            onClick = { navcontroller.navigate("AddItems") },
        ) {
            Icon(Icons.Filled.Add, "Floating action button.")
        }
    }
}

