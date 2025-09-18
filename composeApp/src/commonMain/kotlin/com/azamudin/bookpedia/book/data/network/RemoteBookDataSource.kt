package com.azamudin.bookpedia.book.data.network

import com.azamudin.bookpedia.book.data.dto.BookWorkDto
import com.azamudin.bookpedia.book.data.dto.SearchResponseDto
import com.azamudin.bookpedia.core.domain.DataError
import com.azamudin.bookpedia.core.domain.Result

interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
        resultLimit: Int? = null
    ): Result<SearchResponseDto, DataError.Remote>

    suspend fun getBookDetails(bookWorkId: String): Result<BookWorkDto, DataError.Remote>
}