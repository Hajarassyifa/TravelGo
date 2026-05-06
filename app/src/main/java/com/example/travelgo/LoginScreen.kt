package com.example.travelgo

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.travelgo.ui.theme.TravelGoTheme // Sesuaikan jika beda

@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit, // Perintah pindah ke halaman Register
    onNavigateToHome: () -> Unit      // Perintah pindah ke halaman Home nanti
) {
    // Ini "buku catatan" untuk menyimpan apa yang diketik user
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    // Untuk fitur buka-tutup mata password (sembunyikan/tampilkan)
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        // Judul
        Text(
            text = "Selamat Datang \uD83D\uDC4B", // Emoji tangan melambai
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Masuk untuk melanjutkan perjalananmu",
            fontSize = 14.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Kolom Input Email
        Text(text = "Email", fontSize = 14.sp, fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it }, // Update teks saat ngetik
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("example@mail.com") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Kolom Input Password
        Text(text = "Password", fontSize = 14.sp, fontWeight = FontWeight.Medium)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("••••••••") },
            shape = RoundedCornerShape(12.dp),
            singleLine = true,
            // Logika untuk menyembunyikan tulisan jadi bintang/titik
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            // Ikon mata di sebelah kanan
            trailingIcon = {
                val image = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, contentDescription = "Toggle Password")
                }
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Lupa Password
        Text(
            text = "Lupa Password?",
            color = BluePrimary, // Menggunakan warna biru dari GetStarted tadi
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .align(Alignment.End)
                .clickable { /* TODO: Aksi lupa password */ }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Tombol Masuk
        Button(
            onClick = onNavigateToHome,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
        ) {
            Text("Masuk", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
        }

        Spacer(modifier = Modifier.weight(1f)) // Mendorong teks "Daftar" ke paling bawah

        // Teks Bawah (Belum punya akun? Daftar di sini)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(text = "Belum punya akun? ", color = Color.Gray, fontSize = 14.sp)
            Text(
                text = "Daftar di sini",
                color = BluePrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onNavigateToRegister() } // Pindah ke halaman daftar
            )
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    TravelGoTheme {
        // Karena preview nggak butuh navigasi asli, kita isi kurung kurawal kosong {}
        LoginScreen(onNavigateToRegister = {}, onNavigateToHome = {})
    }
}