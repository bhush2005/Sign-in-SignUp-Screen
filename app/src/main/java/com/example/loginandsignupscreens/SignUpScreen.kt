package com.example.loginandsignupscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SignUpScreen(){

    val darkBlue = Color(0xFF0B2545)
    val LightBlue = Color(0xFF3F72AF)

    var name by remember { mutableStateOf("") }
    var emailAddress by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var dateOfBirth by remember { mutableStateOf("") }


    Box(
        modifier = Modifier.fillMaxSize().background(color = darkBlue)
    ) {
        Column{

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp)
                    .padding(top = 16.dp)
            ) {
                IconButton(
                    onClick = { },
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = LightBlue,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back"
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                Text(
                    text = "Create Account",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                    .background(color = Color.White)
                    .padding(24.dp)
            ) {


                // Name TextField
                Text(
                    "Name",
                    color = Color.Gray,
                )
                TextField(
                    value = name,
                    onValueChange = { name= it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = LightBlue,
                        unfocusedIndicatorColor = LightBlue,
                        cursorColor = LightBlue
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                    ),
                    maxLines = 1 // we can also use "singleLine = true"
                )

                Spacer(modifier = Modifier.height(16.dp))


                // Email Textfeild
                Text(
                    "Email",
                    color = Color.Gray,
                )
                TextField(
                    value = emailAddress,
                    onValueChange = { emailAddress = it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = LightBlue,
                        unfocusedIndicatorColor = LightBlue,
                        cursorColor = LightBlue
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                    ),
                    maxLines = 1 // we can also use "singleLine = true"
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Phone no Text filed
                Text(
                    "Phone",
                    color = Color.Gray,
                )
                TextField(
                    value = phone,
                    onValueChange = { phone = it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = LightBlue,
                        unfocusedIndicatorColor = LightBlue,
                        cursorColor = LightBlue
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                    ),
                    maxLines = 1 // we can also use "singleLine = true"
                )

                Spacer(modifier = Modifier.height(16.dp))

                // DOB text Filed
                Text(
                    "Date of Birth",
                    color = Color.Gray,
                )
                TextField(
                    value = dateOfBirth,
                    onValueChange = { dateOfBirth= it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = LightBlue,
                        unfocusedIndicatorColor = LightBlue,
                        cursorColor = LightBlue
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                    ),
                    maxLines = 1 // we can also use "singleLine = true"
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Password text filed
                Text(
                    "Password",
                    color = Color.Gray,
                )
                TextField(
                    value = password,
                    onValueChange = { password= it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = LightBlue,
                        unfocusedIndicatorColor = LightBlue,
                        cursorColor = LightBlue
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                    ),
                    maxLines = 1 // we can also use "singleLine = true"
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Conferm Pass Text filed
                Text(
                    "Conferm password",
                    color = Color.Gray,
                )
                TextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword= it },
                    modifier = Modifier.fillMaxWidth(),
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = LightBlue,
                        unfocusedIndicatorColor = LightBlue,
                        cursorColor = LightBlue
                    ),
                    textStyle = LocalTextStyle.current.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                    ),
                    maxLines = 1 // we can also use "singleLine = true"
                )


                Spacer(modifier = Modifier.height(40.dp))


                // Signup button
                Button(
                    onClick = { /* TODO: Handle SignUp */ },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LightBlue,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()        // ⬅️ This makes the button full width
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape =
                        RoundedCornerShape(8.dp)   // Optional: rounded corners
                ) {
                    Text(
                        text = "CREATE ACCOUNT",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }


                Row(
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Already have an account?",
                        color = Color.Gray
                    )
                    Text(
                        " Login",
                        color = darkBlue,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable(onClick = {}))
                }


            }
        }
    }
}


@Preview
@Composable
fun PreviewScreen(){
    SignUpScreen()
}
