package com.example.pinililab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration



import com.example.pinililab2.ui.theme.PiniliLab2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PiniliLab2Theme {
                Scaffold{ innerPadding ->
                    BusinessCardApp(
                            modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BusinessCardApp(modifier: Modifier = Modifier) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        // To display a Profile
        Image(
            painter = painterResource(R.drawable.avatar),
            contentDescription = "Profile Picture",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(16.dp))

        //Display the text of the name
        Text(
            text = "Adrian Christian Pinili",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        // Display the text of na Role
        Text(
            text = "Android Developer Student",
            fontSize = 16.sp,
            color = Color.Gray
        )

        // This spacer is the space between role and the email
        Spacer(modifier = Modifier.height(32.dp))

        //This column is to align the email and phone number
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            ContactInfo(
                icon = Icons.Default.Email,
                info = "adrianpinili@gmail.com"
            )

            // This spacer is the space between email and the phone
            Spacer(modifier = Modifier.height(8.dp))

            ContactInfo(
                icon = Icons.Default.Phone,
                info = "+63 930-229-7817"


            )
        }


        var message by remember { mutableStateOf("Hello!") }

        // This spacer is the space between phone number and the button
        Spacer(modifier = Modifier.height(32.dp))

        // This button is interactive button that show message
        Button(onClick = {
            message = if (message == "Hello!") "Welcome to my profile!" else "Hello!"
        }) {
            Text("Click Me")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = message, fontSize = 18.sp, color = Color.Black)
    }
}

@Composable
fun ContactInfo(icon: ImageVector, info: String){
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = icon, contentDescription = null, tint = Color.Black)
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = info,
            style = TextStyle(
                color = Color.Blue,

            )
        )

    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardAppPreview() {
    PiniliLab2Theme {
        BusinessCardApp()
    }
}