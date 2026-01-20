package com.example.loginandsignupscreens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun LoginScreen(){

    val darkBlue = Color(0xFF0B2545)
    val LightBlue = Color(0xFF3F72AF)

    var emailAddress by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ){
        Image(painter = painterResource(R.drawable.students),
            contentDescription = "Student")

        Text(text = "Skip",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 40.dp, end = 24.dp)
                .clickable(onClick = {/*pending*/ })
            )


        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(60.dp))

            Box(
                modifier = Modifier
                    .background(color = darkBlue, shape = CircleShape)
                    .size(160.dp)
                    .border(width = 2.dp, color = Color.White, shape = CircleShape),
                contentAlignment = Alignment.Center
            ){
                Icon(imageVector = Icons.Default.Menu,
                    contentDescription = "Logo",
                    tint = Color.White,
                    modifier = Modifier
                        .size(90.dp)
                        .rotate(-30F))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Welcome back",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
            )

            Spacer(modifier = Modifier.height(120.dp))

            // Details Column
            Column (
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            ){


                // Email Address TextField
                Text("Email Address",
                    color = Color.Gray,
                    )
                TextField(
                    value = emailAddress,
                    onValueChange = { emailAddress = it},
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


                // Password
                Text("Password",
                    color = Color.Gray,
                )
                TextField(
                    value = password,
                    onValueChange = { password = it},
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

                Spacer(modifier = Modifier.height(24.dp))


                // Forgot password
                Text(
                    text = "Forgot Password",
                    color = LightBlue,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.End,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = { })
                )

                Spacer(modifier = Modifier.height(50.dp))


                // Login button
                Button(
                    onClick = { /* TODO: Handle login */ },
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
                        text = "LOGIN",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }


                Row (
                    modifier = Modifier.fillMaxSize(),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.Center
                ){
                    Text("Don't have an account?",
                        color = Color.Gray
                        )
                    Text(" SignUp",
                        color = darkBlue,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable(onClick ={} ))
                }


            }
        }
    }
}

@Preview(showBackground = true)
@Composable
 fun PreviewLogScreen(){
    LoginScreen()
}