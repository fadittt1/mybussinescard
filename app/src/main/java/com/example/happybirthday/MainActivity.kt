package com.example.happybirthday

import android.graphics.Paint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.ui.theme.HappyBirthdayTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HappyBirthdayTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                }
            }
        }
    }
}


@Composable
fun GreetingText(modifier: Modifier = Modifier, greeting: String) {
    Text(
        text = greeting,
        modifier = Modifier
    )
}


@Composable
fun GreetingImage(modifier: Modifier) {
    val image = painterResource(R.drawable.detective_conan_sticker)
    Image(
        painter = image,
        contentDescription = null,
        contentScale = ContentScale.FillWidth,
        modifier = modifier.padding(bottom = 50.dp)
    )
}


@Preview(showBackground = true)
@Composable
fun HappyBirthdayCardPreview() {
    HappyBirthdayTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier.fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ) {

                // header container
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(bottom = 50.dp).fillMaxWidth()
                ) {
                    GreetingImage(modifier = Modifier)

                    // name
                    Text(
                        text = "Maissen Belgacem",
                        fontSize = 24.sp,
                        lineHeight = 28.sp,
                        textAlign = TextAlign.Center
                    )

                    // titile
                    Text(
                        text = "DevOps & Cloud Extraordinaire",
                        fontSize = 16.sp,
                        lineHeight = 22.sp,
                        textAlign = TextAlign.Center
                    )
                }


                // description container
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // phone
                    Row {
                        Icon(
                            imageVector = Icons.Default.Phone,
                            contentDescription = "Phone",
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = "+216 12345678",
                            fontSize = 20.sp,
                            lineHeight = 26.sp,
                            textAlign = TextAlign.Left
                        )
                    }

                    // social
                    Row {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "social",
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = "@AndroidDev",
                            fontSize = 20.sp,
                            lineHeight = 26.sp,
                        )
                    }

                    // email
                    Row {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "social",
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = "maissen@gmail.com",
                            fontSize = 20.sp,
                            lineHeight = 26.sp,
                        )
                    }
                }
            }
        }
    }
}
