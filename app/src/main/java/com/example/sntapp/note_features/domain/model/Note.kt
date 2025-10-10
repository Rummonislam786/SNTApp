package com.example.sntapp.note_features.domain.model


import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.sntapp.ui.theme.*

@Entity
data class Note(
    val title: String,
    val content: String,
    val timestamp: Long,
    val color: Int,
    val favorite: Boolean = false,
    @PrimaryKey val id: Int? = null
) {
    companion object {
        val noteColors = listOf(MyPink,MyBlue,MyGreen,MyViolet,MyYellow,RedOrange, LightGreen, Violet, BabyBlue, RedPink)
    }
}

class InvalidNoteException(message: String): Exception(message)