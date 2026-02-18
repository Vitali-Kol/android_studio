package com.example.esimenerakendus1.feature_navbar.logic.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.esimenerakendus1.navigation.AppDestinations

@Composable
fun AppBottomBar(
    currentRoute: String?,
    onHomeClick: () -> Unit,
    onCreateClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    NavigationBar {

        NavigationBarItem(
            selected = currentRoute == AppDestinations.HOME,
            onClick = onHomeClick,
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text(text = "Home") }
        )

        NavigationBarItem(
            selected = currentRoute == AppDestinations.CREATE,
            onClick = onCreateClick,
            icon = { Icon(Icons.Filled.AddCircle, contentDescription = "Create") },
            label = { Text(text = "Create") }
        )

        NavigationBarItem(
            selected = currentRoute == AppDestinations.PROFILE,
            onClick = onProfileClick,
            icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
            label = { Text(text = "Profile") }
        )
    }

}
