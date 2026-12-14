
package com.example.componentkit.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

enum class Status {
    Pending, Active, Done
}

@Composable
fun StatusChip(
    status: Status,
    modifier: Modifier = Modifier
) {
    val targetColor = when (status) {
        Status.Pending -> Color(0xFFFFE0B2)
        Status.Active -> Color(0xFFBFDBFE)
        Status.Done -> Color(0xFFBBF7D0)
    }

    val textColor = when (status) {
        Status.Pending -> Color(0xFF92400E)
        Status.Active -> Color(0xFF1D4ED8)
        Status.Done -> Color(0xFF166534)
    }

    val containerColor by animateColorAsState(
        targetValue = targetColor,
        label = "statusColor"
    )

    Surface(
        color = containerColor,
        contentColor = textColor,
        shape = RoundedCornerShape(50),
        modifier = modifier
    ) {
        Text(
            text = status.name,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(
                horizontal = 14.dp,
                vertical = 8.dp
            )
        )
    }
}
