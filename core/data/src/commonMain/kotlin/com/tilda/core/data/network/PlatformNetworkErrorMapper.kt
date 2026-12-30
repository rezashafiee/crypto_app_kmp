package com.tilda.core.data.network

import com.tilda.core.domain.NetworkError

@PublishedApi
internal expect fun Throwable.toPlatformNetworkError(): NetworkError?
