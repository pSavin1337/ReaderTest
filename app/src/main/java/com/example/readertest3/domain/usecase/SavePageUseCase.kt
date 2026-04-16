package com.example.readertest3.domain.usecase

import com.example.readertest3.domain.repository.PagePositionRepository
import org.readium.r2.shared.publication.Locator
import javax.inject.Inject

class SavePageUseCase @Inject constructor(
    private val pagePositionRepository: PagePositionRepository
) {
    operator fun invoke(locator: Locator) = pagePositionRepository.savePage(locator)
}