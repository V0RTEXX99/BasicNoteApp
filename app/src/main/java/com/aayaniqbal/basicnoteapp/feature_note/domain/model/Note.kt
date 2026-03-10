package com.aayaniqbal.basicnoteapp.feature_note.domain.model

import android.os.Message
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.aayaniqbal.basicnoteapp.ui.theme.BabyBlue
import com.aayaniqbal.basicnoteapp.ui.theme.DarkGray
import com.aayaniqbal.basicnoteapp.ui.theme.DarkGreen
import com.aayaniqbal.basicnoteapp.ui.theme.DarkPurple
import com.aayaniqbal.basicnoteapp.ui.theme.DarkRed
import com.aayaniqbal.basicnoteapp.ui.theme.LightGreen
import com.aayaniqbal.basicnoteapp.ui.theme.NavyBlue
import com.aayaniqbal.basicnoteapp.ui.theme.PastelYellow
import com.aayaniqbal.basicnoteapp.ui.theme.RedOrange
import com.aayaniqbal.basicnoteapp.ui.theme.RedPink
import com.aayaniqbal.basicnoteapp.ui.theme.Violet

@Entity
data class Note(
    val title: String,
    val content: String,
    val timestamp: Long,
    val color: Int,
    @PrimaryKey val id: Int? = null
) {
    companion object {
        val noteColors = listOf(
            RedOrange,
            RedPink,
            BabyBlue,
            Violet,
            LightGreen,
            PastelYellow,
            //NavyBlue,
            //DarkRed,
            //DarkPurple,
            //DarkGreen
        )
    }
}

class InvalidNoteException(message: String) : Exception(message)
