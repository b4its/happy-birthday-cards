package com.mxlkn.happybirthdays

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mxlkn.happybirthdays.ui.theme.HappyBIrthdaysTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HappyBIrthdaysTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BirthdayCard(
                        name = "Sahabat",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BirthdayCard(name: String, modifier: Modifier = Modifier) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Background Image full screen
            Image(
                painter = painterResource(id = R.drawable.images), // ganti sesuai file
                contentDescription = "Birthday Image",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Text di tengah layar

            Text(
                text = "Selamat Ulang Tahun $name! \uD83C\uDF89",
                fontSize = 16.sp,
                color = Color.White, // warna teks
                modifier = Modifier
                    .align(Alignment.Center)
                    .background(
                        color = Color.Black,
                        shape = RoundedCornerShape(8.dp) // border radius 12.dp
                    )
                    .padding(horizontal = 12.dp, vertical = 6.dp) // padding agar teks tidak nempel
            )


        }

    }


@Preview(showBackground = true)
@Composable
fun BirthdayCardPreview() {
    HappyBIrthdaysTheme {
        BirthdayCard("Sahabat")
    }
}
