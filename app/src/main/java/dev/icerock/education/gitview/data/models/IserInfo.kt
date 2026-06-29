package dev.icerock.education.gitview.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserInfo(
    val login: String,
    val name: String?,
    @SerialName("avatar_url") val avatarUrl: String
)