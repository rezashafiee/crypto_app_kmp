package com.tilda.core.data.network

import com.tilda.core.domain.NetworkError
import io.ktor.client.engine.darwin.DarwinHttpRequestException
import platform.Foundation.NSURLErrorCannotConnectToHost
import platform.Foundation.NSURLErrorCannotFindHost
import platform.Foundation.NSURLErrorDNSLookupFailed
import platform.Foundation.NSURLErrorNetworkConnectionLost
import platform.Foundation.NSURLErrorNotConnectedToInternet
import platform.Foundation.NSURLErrorTimedOut

@PublishedApi
internal actual fun Throwable.toPlatformNetworkError(): NetworkError? =
    generateSequence(this) { it.cause }.firstNotNullOfOrNull { error ->
        when (error) {
            is DarwinHttpRequestException -> when (error.origin.code) {
                NSURLErrorNotConnectedToInternet,
                NSURLErrorCannotFindHost,
                NSURLErrorCannotConnectToHost,
                NSURLErrorNetworkConnectionLost,
                NSURLErrorDNSLookupFailed -> NetworkError.NoInternetError(toString())

                NSURLErrorTimedOut -> NetworkError.TimeoutError(toString())
                else -> null
            }

            else -> null
        }
    }
