package com.example.baserepo.ui.navigation.learn_state

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.Checkbox
import androidx.compose.material.Text
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.baserepo.ui.navigation.learn_state.viewmodel.DemoItem

@Composable
fun CounterSection() {

    var count by remember { mutableStateOf(0) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("remember Counter", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Text("Count: $count")
            Spacer(Modifier.height(8.dp))
            Button(onClick = { count++ }) {
                Text("Increase")
            }
        }
    }
}

/** todo state hoisting **/

@Composable
fun FormSection() {

    var email by rememberSaveable { mutableStateOf("") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {

            Text("State Hoisting + rememberSaveable",
                style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(8.dp))

            CustomTextField(
                value = email,
                onValueChange = { email = it }
            )
        }
    }
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        textStyle = MaterialTheme.typography.bodySmall,
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text("Email") }
    )
}


@Composable
fun DemoItemRow(
    item: DemoItem,
    onClick: () -> Unit

) {
    SideEffect {
        println("Recomposed Item: ${item.id}")
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (item.isSelected)
                MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
            else
                MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(item.title)
            Checkbox(
                checked = item.isSelected,
                onCheckedChange = { onClick() }
            )
        }
    }
}


/**todo derived state */
@Composable
fun DerivedStateSection() {

    var password by remember { mutableStateOf("") }

    val isValid by remember(password) {
        derivedStateOf {
            password.length >= 6
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(Modifier.padding(16.dp)) {

            Text("derivedStateOf Example",
                style = MaterialTheme.typography.titleMedium)

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                textStyle = MaterialTheme.typography.bodySmall,
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Password") }
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {},
                enabled = isValid,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Login")
            }
        }
    }
}
