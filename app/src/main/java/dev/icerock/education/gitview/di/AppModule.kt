package dev.icerock.education.gitview.di

import dev.icerock.education.gitview.data.AppRepository
import dev.icerock.education.gitview.data.network.createHttpClient
import dev.icerock.education.gitview.data.storage.KeyValueStorage
import dev.icerock.education.gitview.ui.auth.AuthViewModel
import dev.icerock.education.gitview.ui.details.RepositoryInfoViewModel
import dev.icerock.education.gitview.ui.list.RepositoriesListViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single { KeyValueStorage(get()) }

    single { createHttpClient(get()) }

    single { AppRepository(get(), get()) }

    viewModel { AuthViewModel(get()) }

    viewModel { RepositoriesListViewModel(get(), get()) }

    viewModel { (ownerName: String, repoName: String) ->
        RepositoryInfoViewModel(get(), get(), ownerName, repoName)
    }
}