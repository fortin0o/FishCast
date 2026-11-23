package com.donald.fishcast.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.donald.fishcast.R
import com.donald.fishcast.domain.model.LocationInfo
import com.donald.fishcast.ui.theme.FishCastTheme

@Composable
fun LocationHeader(
    selectedLocation: LocationInfo,
    onLocationSelected: (LocationInfo) -> Unit,
    isIndonesian: Boolean = true,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp)),
        color = MaterialTheme.colorScheme.primaryContainer,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = stringResource(R.string.location_header_title),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                    )
                    Text(
                        text = if (isIndonesian) selectedLocation.nameId else selectedLocation.nameEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.ArrowDropDown,
                contentDescription = "Pilih Lokasi",
                tint = MaterialTheme.colorScheme.onPrimaryContainer
            )

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                LocationInfo.DEFAULT_LOCATIONS.forEach { location ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = if (isIndonesian) location.nameId else location.nameEn,
                                fontWeight = if (location.id == selectedLocation.id) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        onClick = {
                            onLocationSelected(location)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LocationHeaderPreview() {
    FishCastTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            LocationHeader(
                selectedLocation = LocationInfo.DEFAULT_LOCATIONS.first(),
                onLocationSelected = {},
                isIndonesian = true
            )
        }
    }
}
