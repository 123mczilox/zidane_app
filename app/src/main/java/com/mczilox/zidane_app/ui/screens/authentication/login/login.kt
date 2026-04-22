package com.mczilox.zidane_app.ui.screens.authentication.login

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.mczilox.zidane_app.R
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.mczilox.zidane_app.ui.theme.auxillaryColor
import com.mczilox.zidane_app.ui.theme.primaryColor
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.text.input.KeyboardType
import com.mczilox.zidane_app.ui.theme.greenColor
import com.mczilox.zidane_app.ui.theme.secondaryColor

import androidx.navigation.NavHostController
import com.mczilox.zidane_app.ui.navigation.ROUTES

@Composable
fun LoginScreen(navController: NavHostController, modifier: Modifier = Modifier){
    var emailInput by remember { mutableStateOf(TextFieldValue("")) }
    var passwordInput by remember { mutableStateOf(TextFieldValue("")) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LoginAnimation()

        Text(
            text = "Welcome to Homecare",
            style = TextStyle(
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = primaryColor
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = emailInput,
            onValueChange = { emailInput = it },
            label = { Text(text = "Enter Email") },
            maxLines = 1,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Email,
                    contentDescription = "Email Icon",
                    tint = auxillaryColor
                )
            },
            placeholder = {
                Text(
                    text = "example@gmail.com",
                    style = TextStyle(color = primaryColor)
                )
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = greenColor,
                unfocusedBorderColor = secondaryColor,
            ),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = passwordInput,
            onValueChange = { passwordInput = it },
            label = { Text(text = "Password") },
            maxLines = 1,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Lock,
                    contentDescription = "Password Icon",
                    tint = auxillaryColor
                )
            },
            trailingIcon = {
                Icon(
                    painter = painterResource(id = R.drawable.outline_visibility_24),
                    contentDescription = "Visibility Icon",
                    tint = auxillaryColor
                )
            },
            placeholder = {
                Text(text = "Enter Password",
                    style = TextStyle(color = primaryColor)
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = greenColor,
                unfocusedBorderColor = secondaryColor,
            ),
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
        )
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Forgot Password?",
            color = secondaryColor,
            fontSize = 14.sp,
            modifier = Modifier
                .align(Alignment.End)
                .padding(top = 8.dp)
                .clickable {
                    navController.navigate(ROUTES.ForgotPassword.name)
                }
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(onClick = {
            navController.navigate(ROUTES.Onboarding.name) // Fixed logic: navigate to home or similar
        }) {
            Text(text = "Login")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Don't have an account? ",
                color = primaryColor
            )

            Text(
               
                text = "Register",
                color = greenColor,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    navController.navigate(ROUTES.Register.name)
                }
            )
        }
    }
}

@Composable
fun LoginAnimation() {
    val composition by remember { mutableStateOf(LottieCompositionSpec.RawRes(R.raw.log1)) }
    val lottieComposition by rememberLottieComposition(composition)

    val progress by animateLottieCompositionAsState(
        composition = lottieComposition,
        iterations = LottieConstants.IterateForever
    )

    LottieAnimation(
        composition = lottieComposition,
        progress = { progress },
        modifier = Modifier.size(300.dp),
    )
}
