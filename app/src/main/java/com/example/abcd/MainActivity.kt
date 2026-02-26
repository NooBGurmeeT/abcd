package com.example.abcd

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.abcd.presentation.newsDetails.NewsDetailAcitvity
import com.example.abcd.presentation.newsListing.MainActivityViewModel
import com.example.abcd.presentation.newsListing.NewsListUiState
import com.example.abcd.presentation.newsListing.NewsListingScreenUi
import com.example.abcd.ui.theme.AbcdTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val viewModel: MainActivityViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AbcdTheme {
                NewsListingScreenUi().LayUi(
                    NewsListUiState(
                        isLoading = viewModel.isLoading,
                        newsList = viewModel.newsList,
                        onNewSClick =onNewSClick,
                        onRefresh = {

                        },
                        loadMore = viewModel::loadNextPage,
                        onBackPress = {
                            finish()
                        }
                    )
                )

            }
        }
    }



    private val onNewSClick: (id: Int) -> Unit = { id ->
        val intent = Intent(this, NewsDetailAcitvity::class.java)
        intent.putExtra("id", id)
        startActivity(intent)
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AbcdTheme {
        Greeting("Android")
    }
}