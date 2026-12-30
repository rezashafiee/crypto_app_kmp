package com.tilda.core.data.network

import com.tilda.core.domain.NetworkError
import java.net.ConnectException
import java.net.NoRouteToHostException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

@PublishedApi
internal actual fun Throwable.toPlatformNetworkError(): NetworkError? =
    generateSequence(this) { it.cause }.firstNotNullOfOrNull { error ->
        when (error) {
            is SocketTimeoutException -> NetworkError.TimeoutError(toString())
            is UnknownHostException,
            is ConnectException,
            is NoRouteToHostException -> NetworkError.NoInternetError(toString())

            else -> null
        }
    }
