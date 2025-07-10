package com.dev.notes.feature_notes.domain.util

sealed class OrderType{
    object ascenting:OrderType()
    object descenting:OrderType()

}
