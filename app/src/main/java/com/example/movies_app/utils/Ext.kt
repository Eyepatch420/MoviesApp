package com.example.movies_app.utils

import android.util.Log
import kotlinx.coroutines.flow.Flow

suspend fun <T> Flow<Response<T>>.collectAndHandle(
    onError: (Throwable) -> Unit = {
        Log.e("HomeViewModel", "Error: $it")
    },
    onLoading: () -> Unit = {},
    stateReducer: (T) -> Unit
){
    collect { response ->
        when (response) {
            is Response.Success -> {
                stateReducer(response.data)

        }
            is Response.Error -> {
                onError(Throwable(response.error))
            }
            is Response.Loading -> {
                onLoading()
            }



        }

    }
}