package org.jellyfin.mobile.player.interaction

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Serializable
@Parcelize
data class PlayerWebPreferences(
    val maxStreamingBitrateLocal: Int,
    val maxStreamingBitrateRemote: Int,
    val subtitleAppearance: SubtitleAppearance = SubtitleAppearance(),
) : Parcelable

@Serializable
@Parcelize
data class SubtitleAppearance(
    val font: String = "",
    val textSize: String = "",
    val textWeight: String = "normal",
    val textColor: String = "#ffffff",
    val textBackground: String = "transparent",
    val dropShadow: String = "",
    val verticalPosition: String = "0",
) : Parcelable
