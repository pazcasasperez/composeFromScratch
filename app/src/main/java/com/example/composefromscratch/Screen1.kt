package com.example.composefromscratch

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composefromscratch.ui.theme.*

private val CompactPadding = PaddingValues(horizontal = 4.dp)

@Composable
fun Screen1(onGoToDetail: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Botones", style = MaterialTheme.typography.headlineMedium)
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .weight(1f) // ocupa todo el espacio libre y empuja el botón final abajo
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = CompactPadding
                ) { Text("Relleno") }
            }
            item {
                FilledTonalButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = CompactPadding
                ) { Text("Tonal") }
            }
            item {
                OutlinedButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = CompactPadding
                ) { Text("Contorno") }
            }
            item {
                TextButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = CompactPadding
                ) { Text("Texto") }
            }
            item {
                ElevatedButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = CompactPadding
                ) { Text("Elevado") }
            }
            item {
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = CompactPadding,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple80,
                        contentColor = Purple40,
                    )

                ) { Text("Theme") }
            }
            item {
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = CompactPadding
                ) {
                    Icon(Icons.Filled.Star, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Icono")
                }
            }
            item {
                Button(
                    onClick = { },
                    enabled = false,
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = CompactPadding
                ) { Text("Inactivo") }
            }
            item {
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = CompactPadding,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    )
                ) { Text("Error") }
            }
        }
        Button(
            onClick = onGoToDetail,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ir a DetailActivity")
        }
    }
}
