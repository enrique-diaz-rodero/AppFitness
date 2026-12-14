package com.enriquediaz.appfitness.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.enriquediaz.appfitness.FitnessApp
import com.enriquediaz.appfitness.model.WeightTracking
import com.enriquediaz.appfitness.ui.theme.AppFitnessTheme

@Composable
fun WeightTrackingItem(weightTracking: WeightTracking) {
    Row(Modifier.fillMaxWidth().padding(8.dp)) {
        Text(text = formatDate(weightTracking.data),
            modifier = Modifier.weight(1f))
        Text(text = "${weightTracking.pes} Kg",
            modifier = Modifier.weight(1f).testTag("weight_history_item"))
    }
}

@Preview(showBackground = true)
@Composable
fun WeightTrackingItemPreview() {
    var weightTracking = WeightTracking(System.currentTimeMillis(),
        75.0)
    AppFitnessTheme {
        WeightTrackingItem(weightTracking)
    }
}