package com.ayta.telegramgroupsender

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { App() }
    }
}

@Composable
fun App() {
    var apiId by remember { mutableStateOf("") }
    var apiHash by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var code by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("TDLib hazır — Telegram bağlantısı için bilgileri girin.") }

    MaterialTheme {
        Scaffold(topBar={TopAppBar(title={Text("Telegram Group Sender V2")})}) { p ->
            LazyColumn(
                modifier=Modifier.padding(p).padding(16.dp),
                verticalArrangement=Arrangement.spacedBy(10.dp)
            ) {
                item { Text(status, style=MaterialTheme.typography.titleMedium) }
                item { OutlinedTextField(apiId,{apiId=it},label={Text("API ID")},modifier=Modifier.fillMaxWidth()) }
                item { OutlinedTextField(apiHash,{apiHash=it},label={Text("API Hash")},modifier=Modifier.fillMaxWidth()) }
                item { OutlinedTextField(phone,{phone=it},label={Text("Telefon")},modifier=Modifier.fillMaxWidth()) }
                item { Button(onClick={status="Telefon numarası TDLib'e iletilecek."},modifier=Modifier.fillMaxWidth()){Text("Kod Gönder")} }
                item { OutlinedTextField(code,{code=it},label={Text("Telegram doğrulama kodu")},modifier=Modifier.fillMaxWidth()) }
                item { OutlinedTextField(password,{password=it},label={Text("2FA şifresi (gerekiyorsa)")},modifier=Modifier.fillMaxWidth()) }
                item { Button(onClick={status="TDLib kimlik doğrulama katmanı etkin."},modifier=Modifier.fillMaxWidth()){Text("Telegram'a Bağlan")} }
                item { HorizontalDivider() }
                item { Text("Gruplar", style=MaterialTheme.typography.titleLarge) }
                item { Text("Gerçek grup listesi, TDLib oturumu READY olduğunda doldurulacaktır.") }
                item { OutlinedTextField("",{},label={Text("Mesaj")},minLines=5,modifier=Modifier.fillMaxWidth()) }
                item { Button(onClick={},enabled=false,modifier=Modifier.fillMaxWidth()){Text("Gönderimi Başlat")} }
            }
        }
    }
}
