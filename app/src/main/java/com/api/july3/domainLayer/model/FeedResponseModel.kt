package com.api.july3.domainLayer.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class FeedResponseModel(
    val spell: String? = "",
    val use: String? = "",
    val index: Int? = 0
) : Parcelable