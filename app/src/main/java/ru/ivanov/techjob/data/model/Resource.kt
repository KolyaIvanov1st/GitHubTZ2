package ru.ivanov.techjob.data.model

sealed class Resource<out T> {
    data class Success<out T>(val data: T) : Resource<T>()  // ← Добавлено "data:"
    data class Error(val message: String, val code: Int? = null) : Resource<Nothing>()
    object Loading : Resource<Nothing>()

    fun <R> map(transform: (T) -> R): Resource<R> = when (this) {
        is Success -> Success(transform(data))  // ← Теперь data доступно
        is Error -> Error(message, code)
        Loading -> Loading
    }
}