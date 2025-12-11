package com.example.postsapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.postsapp.model.Post
import com.example.postsapp.repository.PostRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class PostViewModel @Inject constructor(private val postRepository: PostRepository) : ViewModel() {

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts


    // as apps starts , we will get the data that time only.
    init {
        fetchPosts()
    }


    private fun fetchPosts() {
        try {
            viewModelScope.launch {
                _posts.value = postRepository.getData()
//                Log.d("PostViewModel", "Posts fetched: ${_posts.value}")
            }
        } catch (e : Exception) {
            throw Exception("Error fetching posts", e)
        }
    }
}





// if i am using DI then after, If i will pass anything inside the viewmodel, without creating
// viewmodel factory, Hilt takes care of all these, we don't have to worry.