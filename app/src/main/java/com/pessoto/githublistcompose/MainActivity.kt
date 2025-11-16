package com.pessoto.githublistcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pessoto.githublistcompose.navigation.GitHubListNavigation
import com.pessoto.githublistcompose.ui.theme.GithubListComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GithubListComposeTheme {
                GitHubListNavigation()
            }
        }
    }
}
