package com.asmaa.myapplication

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.asmaa.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                ModuleMyScreenTO3Parts()
            }
        }
    }
}
@Composable
fun ModuleMyScreenTO3Parts(){
    Column(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.part_1),
            contentDescription = "PartOneOfMyPhoto",
            modifier = Modifier.weight(1f).fillMaxSize().padding(start = 8.dp, top = 30.dp, end = 8.dp, bottom = 0.dp)
            , contentScale = ContentScale.Fit,


        )
        Image(
            painter = painterResource(R.drawable.part_2),
            contentDescription = "PartTwoOfMyPhoto",
            modifier = Modifier.weight(1f).fillMaxSize().padding(start = 8.dp, top = 0.dp, end = 8.dp, bottom = 0.dp),
            contentScale = ContentScale.Fit
        )

        Column (modifier = Modifier.weight(1f).fillMaxSize().padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally ){

         Row (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly,
             verticalAlignment = Alignment.CenterVertically) {
                 Text(
                     text = "Name", fontSize = 24.sp,
                     fontWeight = FontWeight.Bold,
                     color = Color.Black
                 )
                 Spacer(modifier = Modifier.width(8.dp))
                 Text(
                     text = "Asmaa Sayed",
                     fontSize = 24.sp,
                     fontWeight = FontWeight.Bold,
                     color = Color.Blue
                 )
             }
               Spacer(modifier = Modifier.width(16.dp))
            Text (text = "This Is My Task", fontSize = 35.sp, color = Color.DarkGray, modifier = Modifier.offset(y = (26).dp))
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ModuleMyScreenTO3PartsPreview() {
    ModuleMyScreenTO3Parts()
}