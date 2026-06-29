package dev.icerock.education.gitview.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
@Serializable
data class Repository(
    val id: Long,
    val name: String,
    val language: String?,
    @SerialName("full_name") val fullName: String,
    val description: String?,
    @SerialName("stargazers_count") val stars: Int,
    @SerialName("forks_count") val forks: Int,
    @SerialName("watchers_count") val watchers: Int,
    @SerialName("html_url") val htmlUrl: String,
    val license: License?,
    @SerialName("default_branch") val defaultBranch: String
)

@Serializable
data class License(
    val name: String
)