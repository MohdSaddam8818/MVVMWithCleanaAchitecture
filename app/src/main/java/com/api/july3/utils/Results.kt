package com.api.july3.utils

sealed class Results<out T> {
    data class Success<T>(val data:T): Results<T>()
    data class Error(val errorMessage: String): Results<Nothing>()
    data object Loading: Results<Nothing>()
}