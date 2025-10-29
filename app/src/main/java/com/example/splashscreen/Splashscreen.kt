package com.example.splashscreen

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.NYtimeprojectBooks.R
import kotlinx.coroutines.delay

@Composable
fun Splash(navController: NavController){

    LaunchedEffect(keys = arrayOf(true)) {
        delay(2000)
        navController.navigate("home")

    }


        Box(modifier= Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
            Image(painter = painterResource(id = R.drawable.logo), contentDescription = "logo", modifier = Modifier.width(130.dp).height(130.dp))
        }

}
