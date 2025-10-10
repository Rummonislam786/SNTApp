package com.example.sntapp.note_features.domain.util

sealed class OrderType {
    object Ascending : OrderType()
    object Descending : OrderType()
}


