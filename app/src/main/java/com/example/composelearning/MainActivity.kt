package com.example.composelearning

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val painter = painterResource(id = R.drawable.user)
            val name = "Nezha"
            val location = "Zhengzhou, China"
            val appName = "AgoraMeet"
            val painter2 = painterResource(id = R.drawable.plus)
            val painter3 = painterResource(id = R.drawable.heart)

            LazyColumn () {
                item {
                    TopBar(
                        painter3 = painter2,
                        appName =appName,
                        painter2 = painter3
                    )
                }

                item {
                    Stories(
                        painter = painter,
                        userName = name
                    )
                }

                items(7) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(1f)
                            .padding(30.dp)

                    ) {
                        InstagramHead(
                            painter = painter,
                            userName = name,
                            location = location,
                        )
                    }

                    InstagramPost(
                        painter = painter
                    )

                    val images = listOf<Painter>(
                        painterResource(R.drawable.heart),
                        painterResource(R.drawable.chat),
                        painterResource(R.drawable.send),
                        painterResource(R.drawable.save)
                    )

                    InstagramResponse(images)

                }
            }

                val images2 = listOf<Painter>(
                    painterResource(R.drawable.home),
                    painterResource(R.drawable.reel),
                    painterResource(R.drawable.message),
                    painterResource(R.drawable.search),
                    painterResource(R.drawable.profile),
                )

            InstagramFooter(images2)

        }

    }
}

@Composable
fun TopBar(
    painter3: Painter,
    appName: String,
    painter2: Painter,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 0.dp, vertical = 15.dp)
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
        ) {
            Image(
                painter = painter3,
                contentDescription = null
            )
        }

        Box() {
            Text(appName,
                fontSize = 30.sp,
                style = TextStyle(
                fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                textDecoration = TextDecoration.LineThrough
            ))
        }

        Box(
            modifier = Modifier
                .size(20.dp)
        ) {
            Image(
                painter = painter2,
                contentDescription = null
            )

        }
    }
}

@Composable
fun Stories(
    painter: Painter,
    userName: String
) {
    LazyRow (
        modifier = Modifier.padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(7) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painter,
                    userName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(60.dp)

                )

                Text(userName)
            }
        }
    }
}
@Composable
fun InstagramHead(
    painter: Painter,
    userName: String,
    location: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {

        // Profile Image
        Image(
            painter = painter,
            contentDescription = userName,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)

        )

        Spacer(modifier = Modifier.width(12.dp))

        // Name + Location
         Column(){
            Text(text = userName, style = TextStyle(color = Color.Black,
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = FontFamily.SansSerif))
            Text(text = location)
        }
    }
}


@Composable
fun InstagramPost(
    painter: Painter,
    modifier: Modifier = Modifier
) {
    Row () {
        // post images
        Image(
            painter = painter,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)

        )
    }
}

@Composable
fun InstagramResponse(
    images: List<Painter>
){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        images.forEach { painter ->
            Image(
                painter = painter,
                contentDescription = null,
                modifier = Modifier
                    .height(20.dp)
                    .padding(horizontal = 5.dp, vertical = 0.dp)
            )
        }
    }
}

@Composable
fun InstagramFooter (
    images: List<Painter>
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .height(60.dp)
            .padding(horizontal = 27.dp, vertical = 3.dp),
        horizontalArrangement = Arrangement.spacedBy(50.dp),
        verticalAlignment = Alignment.Bottom
    ) {
        images.forEach { painter ->
            Image(
                painter = painter,
                contentDescription = null,
                modifier = Modifier
                    .height(20.dp)
            )
        }
    }
}