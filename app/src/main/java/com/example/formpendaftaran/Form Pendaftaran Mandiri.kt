package com.example.formpendaftaran

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val lightpurple = Color(0xFFE1D5FA)

val deepPurple = Color(0xFF000000)

@Composable
fun formscreen() {
    var nama by remember { mutableStateOf("") }
    var jeniskelamin by remember { mutableStateOf("") }
    var statusperkawinan by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }

    val pilihanjeniskelamin = listOf("Laki-Laki", "Perempuan")
    val pilihanstatusperkawinan = listOf("Janda", "Lajang", "Duda")

    fun submitData(){
        println("---Data Pendaftaran---")
        println("Nama: $nama")
        println("Jenis Kelamin: $jeniskelamin")
        println("Status Perkawinan: $statusperkawinan")
        println("Alamat: $alamat")
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background

    ){
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(lightpurple)
                .padding(16.dp),
                contentAlignment = Alignment.CenterStart
            ){
                Text(
                    text = "Formulir Pendaftaran",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = deepPurple
                )
            }
            Column(modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Nama Lengkap", fontWeight = FontWeight.SemiBold, fontSize = 12.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = nama,
                        onValueChange = {nama=it},
                        modifier = Modifier.fillMaxSize(),
                        placeholder = {Text(text = "Isian Nama Lengkap")},
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )
                }
                Column (modifier = Modifier.fillMaxWidth()){
                    Text(text = "Jenis Kelamin", fontWeight = FontWeight.SemiBold, fontSize = 12.sp, color = Color.Black)
                    pilihanjeniskelamin.forEach { text ->
                        Row (
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (text==jeniskelamin),
                                    onClick = {jeniskelamin=text}

                                )
                                .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                        ){
                            RadioButton(
                                selected = (text==jeniskelamin),
                                onClick = {jeniskelamin=text},
                                colors = RadioButtonDefaults.colors(selectedColor = deepPurple)
                            )
                            Text(text = text, modifier = Modifier.padding(start = 8.dp))


                        }
                    }
                }

                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Status Perkawinan", fontWeight = FontWeight.SemiBold, fontSize = 12.sp, color = Color.Black)
                    pilihanstatusperkawinan.forEach { text ->
                        Row (
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (text == statusperkawinan),
                                    onClick = {statusperkawinan=text}
                                )
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically

                        ){
                            RadioButton(
                                selected = (text== statusperkawinan),
                                onClick = {statusperkawinan=text},
                                colors = RadioButtonDefaults.colors(selectedColor = deepPurple)
                            )
                            Text(text = text, modifier = Modifier.padding(start = 8.dp))
                        }
                    }
                }
                Column (modifier = Modifier.fillMaxWidth()){
                    Text(text = "Alamat", fontWeight = FontWeight.SemiBold, fontSize = 12.sp, color = Color.Black)
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = alamat,
                        onValueChange ={alamat=it},
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {Text(text = "Alamat")},
                        singleLine = true,
                        shape = RoundedCornerShape(8.dp)
                    )
                }
                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = {submitData()},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = deepPurple)
                ) {
                    Text(text = "Submit", fontSize = 18.sp, color = Color.White)
                }
            }
        }
    }
}