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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
        // my ui components wiil be here
        // GreetingText(greeting = "connichiwa Maissen Belgacem the greatest DevOps engineer ever")

        Surface (
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {

            Column (
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxHeight(),
                // verticalArrangement = Alignment.Center
            )
            {
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(bottom = 50.dp)
                ) {
                    GreetingImage(modifier = Modifier)
                    Text(
                        text = "Maissen Belgacem",
                        fontSize = 15.sp,
                        lineHeight = 60.sp,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "DevOps & Cloud extraordinate",
                        fontSize = 10.sp,
                        lineHeight = 60.sp,
                        textAlign = TextAlign.Center
                    )
                }

                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "+216 12345678",
                        fontSize = 50.sp,
                        lineHeight = 60.sp,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "@AndroidDev",
                        fontSize = 50.sp,
                        lineHeight = 60.sp,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "maissen.developer500@gmail.com",
                        fontSize = 50.sp,
                        lineHeight = 60.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

    }
}