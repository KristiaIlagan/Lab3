
package com.example.componentkit.ui.showcase

import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.components.KitButton
import com.example.componentkit.ui.components.KitCard
import com.example.componentkit.ui.components.KitSearchBar
import com.example.componentkit.ui.components.KitTextField
import com.example.componentkit.ui.components.Status
import com.example.componentkit.ui.components.StatusChip

@Composable
fun ComponentShowcaseScreen(
    useDynamic: Boolean,
    onDynamicChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable { mutableStateOf("") }
    var expanded by rememberSaveable { mutableStateOf(false) }
    var status by rememberSaveable { mutableStateOf(Status.Pending) }
    var searchQuery by rememberSaveable { mutableStateOf("") }

    val dynamicSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // BLUE WELCOME HEADER
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "COMPONENT LIBRARY",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color.White.copy(alpha = 0.8f)
                    )

                    Text(
                        text = "Welcome!",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White
                    )

                    Text(
                        text = "Build beautiful interfaces with reusable Material 3 components.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }

            // SEARCH SECTION
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Find Components",
                    style = MaterialTheme.typography.titleLarge
                )

                KitSearchBar(
                    value = searchQuery,
                    onValueChange = { searchQuery = it }
                )
            }

            // DYNAMIC COLOR SETTINGS
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Dynamic Color",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = if (dynamicSupported)
                                "Use colors from your device"
                            else
                                "Requires Android 12 or newer",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Switch(
                        checked = useDynamic && dynamicSupported,
                        onCheckedChange = onDynamicChange,
                        enabled = dynamicSupported
                    )
                }
            }

            // PERSONALIZE SECTION
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Personalize",
                    style = MaterialTheme.typography.titleLarge
                )

                KitTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = "Enter your name"
                )
            }

            // STATUS SECTION
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "Component Status",
                    style = MaterialTheme.typography.titleLarge
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = "Current Status",
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                StatusChip(status = status)
                            }
                        }

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            KitButton(
                                text = "Next Status",
                                onClick = {
                                    status = Status.entries[
                                        (status.ordinal + 1) % Status.entries.size
                                    ]
                                }
                            )

                            KitButton(
                                text = "Reset",
                                onClick = {
                                    status = Status.Pending
                                }
                            )
                        }
                    }
                }
            }

            // EXPANDABLE SHOWCASE CARD
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Reusable Component",
                    style = MaterialTheme.typography.titleLarge
                )

                KitCard(
                    title = "Lab 3 Showcase",
                    subtitle = "Tap to explore this component",
                    expanded = expanded,
                    onExpandedChange = { expanded = it },
                    trailing = {
                        StatusChip(status = status)
                    }
                ) {
                    Text(
                        text = "Hello, ${name.ifBlank { "student" }}!",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "This card demonstrates reusable Material 3 styling and smooth animations.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}
