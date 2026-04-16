package com.example.readertest3.presentation

import org.readium.r2.shared.publication.Locator
import org.readium.r2.shared.publication.Publication

data class EpubReaderState(
    val isLoading: Boolean = false,
    val initialLocator: Locator? = null,
    val currentPage: Int = 0,
    val pageCount: Int = 0,
    val publication: Publication? = null,
    val isError: Boolean = false,
)
