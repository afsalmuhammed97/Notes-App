package com.dev.notes.feature_notes.domain.util

sealed class OrderType{
    object Ascending:OrderType()
    object Descending:OrderType()

}
