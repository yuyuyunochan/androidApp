package dev.icerock.education.gitview.data

import dev.icerock.education.gitview.data.models.UserInfo
import dev.icerock.education.gitview.data.network.createHttpClient
import dev.icerock.education.gitview.data.storage.KeyValueStorage
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class AppRepository(
    private val httpClient: HttpClient,
    private val storage: KeyValueStorage
) {

    suspend fun getRepositories(): List<Repository> {
        return httpClient.get("user/repos?per_page=10&sort=updated").body()
    }

    suspend fun getRepository(ownerName: String, repoName: String): Repository {
        return httpClient.get("repos/$ownerName/$repoName").body()
    }

    suspend fun getRepositoryReadme(
        ownerName: String,
        repoName: String,
        branchName: String
    ): String {
        return httpClient.get(
            "https://raw.githubusercontent.com/$ownerName/$repoName/$branchName/README.md"
        ).body()
    }

    suspend fun signIn(token: String): UserInfo {
        storage.authToken = token
        return try {
            httpClient.get("user").body()
        } catch (e: Exception) {
            storage.authToken = null
            throw e
        }
    }
}