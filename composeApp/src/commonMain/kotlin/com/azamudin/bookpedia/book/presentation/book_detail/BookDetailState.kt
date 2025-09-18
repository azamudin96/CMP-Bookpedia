package com.azamudin.bookpedia.book.presentation.book_detail

import com.azamudin.bookpedia.book.domain.Book

data class BookDetailState(
    val isLoading: Boolean = true,
    val isFavorite: Boolean = false,
    val book: Book? = null
)
