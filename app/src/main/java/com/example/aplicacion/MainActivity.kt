 package com.example.aplicacion

 import androidx.compose.foundation.Image
 import androidx.compose.foundation.background
 import androidx.compose.foundation.layout.Arrangement
 import androidx.compose.foundation.layout.Column
 import androidx.compose.foundation.layout.Row
 import androidx.compose.foundation.layout.Spacer
 import androidx.compose.foundation.layout.fillMaxSize
 import androidx.compose.foundation.layout.fillMaxWidth
 import androidx.compose.foundation.layout.height
 import androidx.compose.foundation.layout.padding
 import androidx.compose.foundation.layout.width
 import androidx.compose.material.icons.Icons
 import androidx.compose.material.icons.filled.Lock
 import androidx.compose.material.icons.filled.Person
 import androidx.compose.material3.ButtonColors
 import androidx.compose.material3.Checkbox
 import androidx.compose.material3.CheckboxDefaults
 import androidx.compose.material3.Icon
 import androidx.compose.material3.OutlinedButton
 import androidx.compose.material3.Scaffold
 import androidx.compose.material3.Text
 import androidx.compose.material3.TextField
 import androidx.compose.runtime.Composable
 import androidx.compose.runtime.getValue
 import androidx.compose.runtime.mutableStateOf
 import androidx.compose.runtime.remember
 import androidx.compose.runtime.setValue
 import androidx.compose.ui.Alignment
 import androidx.compose.ui.Modifier
 import androidx.compose.ui.graphics.Color
 import androidx.compose.ui.res.painterResource
 import androidx.compose.ui.text.input.PasswordVisualTransformation
 import androidx.compose.ui.tooling.preview.Preview
 import androidx.compose.ui.unit.dp


 @Composable
 @Preview

 fun login(){
     Scaffold(containerColor = Color(0xFF5C8ABF)) {innerPadding ->
         Column(modifier = Modifier
             .padding(innerPadding)
             .fillMaxSize(),verticalArrangement = Arrangement.Center
                 ,horizontalAlignment = Alignment.CenterHorizontally){
             Row(modifier = Modifier
                 .padding(30.dp)
                 .fillMaxWidth()) {
                 Image(
                     painter = painterResource(id = R.drawable.punto),
                     contentDescription = "Imagen de marca"
                 )
             }
             var text = remember { mutableStateOf("") }

                 TextField(
                     value = "",
                     onValueChange = { newText -> text },
                         label = {
                             Row() {
                                 Icon(
                                     imageVector = Icons.Default.Person,
                                     contentDescription = "Imagen user"
                                 )
                                 Text("Usuario")
                             }
                         }
                 )
             Spacer (modifier = Modifier.height(20.dp))
             var password = remember { mutableStateOf("") }
                 TextField(
                     value = "",
                     onValueChange = { newPassword -> password  },
                     label = {
                         Row() {
                             Icon(
                                 imageVector = Icons.Default.Lock,
                                 contentDescription = "Imagen pass"
                             )
                             Text("Contraseña")
                         }
                     },
                     visualTransformation = PasswordVisualTransformation()
                 )
             Spacer (modifier = Modifier.height(30.dp))
             Row(modifier = Modifier.padding(20.dp)){
                 OutlinedButton(onClick = { /* Acción */ },
                     colors = ButtonColors(
                         containerColor = Color.White,
                         contentColor = Color.Black,
                         disabledContentColor = Color.Gray,
                         disabledContainerColor = Color.Black
                     ),
                     modifier = Modifier.padding(15.dp)
                 ) {
                     Text("Login")
                 }
                 OutlinedButton(onClick = { /* Acción */ },
                     colors = ButtonColors(
                         containerColor = Color.White,
                         contentColor = Color.Black,
                         disabledContentColor = Color.Gray,
                         disabledContainerColor = Color.Black
                     ),
                     modifier = Modifier.padding(15.dp)
                 ) {
                     Text("Register")
                 }
             }
         }
     }
 }
 @Composable
 @Preview

 fun register(){
     Scaffold(containerColor = Color(0xFF5C8ABF)){innerPadding->
         Column(modifier = Modifier.padding(innerPadding),verticalArrangement = Arrangement.Center
             ,horizontalAlignment = Alignment.CenterHorizontally){
            Row(modifier = Modifier.height(100.dp).background(Color.Black).fillMaxWidth()){
                Column(modifier = Modifier.weight(1f)){}
                Column(modifier = Modifier.weight(1f)){
                    Image(
                        painter = painterResource(id = R.drawable.punto),
                        contentDescription = "Imagen de marca"
                    )
                }
                Column(modifier = Modifier.weight(1f)){}
            }
             Spacer(modifier = Modifier.height(60.dp))
             TextField(
                 value = "",
                 onValueChange = {  },
                 label = {
                     Row() {
                         Text("Correo Electrónico")
                     }
                 }
             )
             Spacer(modifier = Modifier.height(60.dp))
             TextField(
                 value = "",
                 onValueChange = {  },
                 label = {
                     Row() {
                         Icon(
                             imageVector = Icons.Default.Person,
                             contentDescription = "Imagen user"
                         )
                         Text("Nombre de Usuario")
                     }
                 }
             )
             Spacer(modifier = Modifier.height(60.dp))
             TextField(
                 value = "",
                 onValueChange = {  },
                 label = {
                     Row() {
                         Icon(
                             imageVector = Icons.Default.Lock,
                             contentDescription = "Imagen pass"
                         )
                         Text("Contraseña")
                     }
                 }
             )
             Spacer(modifier = Modifier.height(60.dp))
             var isChecked by remember { mutableStateOf(false) }
             Row(
                 verticalAlignment = Alignment.CenterVertically
             ) {
                 Checkbox(
                     checked = isChecked,
                     onCheckedChange = { isChecked = it },
                 )
                 Spacer(modifier = Modifier.width(8.dp))
                 Text(text = "Acepto los términos y condiciones de Punto S.L y asociados")
             }
             Spacer(modifier = Modifier.height(60.dp))
             Row(
                 verticalAlignment = Alignment.CenterVertically
             ) {
                 Checkbox(
                     checked = isChecked,
                     onCheckedChange = { isChecked = it },
                 )
                 Spacer(modifier = Modifier.width(8.dp))
                 Text(text = "Quiero recibir actualizaciones y avisos sobre la marca ")
             }
             Spacer(modifier = Modifier.height(40.dp))
             OutlinedButton(onClick = { /* Acción */ },
                 colors = ButtonColors(
                     containerColor = Color.White,
                     contentColor = Color.Black,
                     disabledContentColor = Color.Gray,
                     disabledContainerColor = Color.Black
                 ),
                 modifier = Modifier.padding(15.dp)
             ) {
                 Text("Registrarme")
             }
         }
     }
 }


