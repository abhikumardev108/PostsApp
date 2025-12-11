package com.example.postsapp.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.postsapp.viewmodel.PostViewModel


@Composable
fun PostScreen(postViewModel: PostViewModel = hiltViewModel()) {


    // it makes compose UI react to flow changes.
    val posts by postViewModel.posts.collectAsState()


    Scaffold(
        topBar = {
            TopAppBar()
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            LazyColumn {
                items(posts) { post ->
                    PostScreenItem(post)
                }
            }
        }
    }
}

