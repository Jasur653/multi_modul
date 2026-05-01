package com.cscroner.entity.mapper

import com.cscroner.core.model.Quote
import com.cscroner.entity.local.QuoteDto
import com.cscroner.entity.local.QuoteEntity

fun QuoteDto.toEntity() = QuoteEntity(id = id, text = quote, author = author)
fun QuoteEntity.toDomain() = Quote(id = id, text = text, author = author)