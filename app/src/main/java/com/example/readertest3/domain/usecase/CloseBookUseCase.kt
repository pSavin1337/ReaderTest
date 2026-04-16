package com.example.readertest3.domain.usecase

import com.example.readertest3.domain.repository.EpubRepository
import javax.inject.Inject

class CloseBookUseCase @Inject constructor(
    private val epubRepository: EpubRepository
) {
    operator fun invoke() = epubRepository.closePublication()
}