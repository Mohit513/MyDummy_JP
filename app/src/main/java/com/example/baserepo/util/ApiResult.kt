package com.example.baserepo.util

sealed class ApiResult<out T> {
    data object Loading : ApiResult<Nothing>()
    data class Success<T>(val data: T) : ApiResult<T>()
    data class HttpError(val code: Int, val message: String) : ApiResult<Nothing>()
    data object NoInternet : ApiResult<Nothing>()
    data class Failure(val throwable: Throwable) : ApiResult<Nothing>()
}
