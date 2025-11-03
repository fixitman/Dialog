package com.example.dialog

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.core.content.edit


@Composable
fun Navigation(innerPadding: PaddingValues){
    val navController = rememberNavController()
    NavHost(navController,Screen.MainScreen.route) {
        composable(Screen.MainScreen.route){
            MainScreen(modifier = Modifier.padding(innerPadding))
        }
    }
}

sealed class Screen(val route: String){
    object MainScreen: Screen(route = "main_screen")
    object MyDialog: Screen("my_dialog")
    object OtherScreen: Screen("other_screen")

}

@Composable
fun MainScreen(
    modifier: Modifier = Modifier
        .fillMaxSize(),
){

    var showDialog by remember {mutableStateOf(false)}

    val prefs = LocalContext.current.getSharedPreferences("dialogTest", Context.MODE_PRIVATE)
    prefs.edit(){
        putString("ADDRESS", "http://fixitmanmike2.ddns.net")
        putString("USERNAME", "mike")
        putString("PASSWORD", "Penny1992")
        apply()
    }

    Column(
        modifier = modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text=prefs.getString("ADDRESS","none found")!!,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Default,
            modifier = Modifier
                .background(Color.Yellow)
                .fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontStyle = FontStyle.Italic
        )
        Text(text="text2")
        Text(text="text3")
        Button(
            onClick = {showDialog = true}
        ){
            Text(text="Click Me")
        }
    }

    if(showDialog){
        MyDialog(setShowDialog = {b-> showDialog = b})
    }
}

@Composable
fun MyDialog(
    setShowDialog: (Boolean)-> Unit,
 ){
    Dialog(
        onDismissRequest = {
        //    setShowDialog(false)
        }

    ){
        Card(
            modifier = Modifier,
        ){
            Column(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surface)
                    .border(BorderStroke(8.dp,MaterialTheme.colorScheme.onSurface ))
                    .padding(24.dp)
                    ,
                verticalArrangement = Arrangement.SpaceEvenly,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Text(
                        modifier = Modifier
                            .fillMaxWidth(1f),
                        text = "title",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )


                }
                Spacer(Modifier.height(32.dp))
                Button(
                    onClick = {
                        setShowDialog(false)
                    },
                    Modifier

                ) {
                    Text(
                        text = "Button",
                        Modifier
                            .padding(4.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun OtherScreen(modifier:Modifier = Modifier){

}
