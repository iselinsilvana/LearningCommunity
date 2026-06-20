package com.iselinsilvana.learningcommunity.di

import androidx.room.Room
import com.iselinsilvana.learningcommunity.data.CommunityMemberMediator
import com.iselinsilvana.learningcommunity.data.CommunityMembersQueryHandler
import com.iselinsilvana.learningcommunity.data.CommunityMembersQueryHandlerImpl
import com.iselinsilvana.learningcommunity.data.local.LearningCommunityDatabase
import com.iselinsilvana.learningcommunity.data.remote.CommunityService
import com.iselinsilvana.learningcommunity.ui.CommunityViewModel
import com.iselinsilvana.learningcommunity.data.local.daos.CommunityMemberDAO
import com.iselinsilvana.learningcommunity.data.local.daos.ConnectionIdDAO
import com.iselinsilvana.learningcommunity.data.local.daos.RemoteKeyDAO
import com.skydoves.retrofit.adapters.arrow.EitherCallAdapterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit

fun provideLogging(): HttpLoggingInterceptor {
    return HttpLoggingInterceptor().apply { setLevel(HttpLoggingInterceptor.Level.BASIC) }
}

fun provideHttpClient(logging: HttpLoggingInterceptor): OkHttpClient {
    return OkHttpClient.Builder().apply {
        addInterceptor(logging)
        readTimeout(60, TimeUnit.SECONDS)
        connectTimeout(60, TimeUnit.SECONDS)
    }.build()
}

val networkJson = Json { ignoreUnknownKeys = true }

fun provideRetrofit(
    okHttpClient: OkHttpClient,
): Retrofit {
    return Retrofit.Builder()
        .baseUrl("https://tandem2019.web.app/api/")
        .client(okHttpClient)
        .addConverterFactory(networkJson.asConverterFactory("application/json".toMediaType()))
        .addCallAdapterFactory(EitherCallAdapterFactory.create())
        .build()
}

fun provideCommunityService(retrofit: Retrofit): CommunityService =
    retrofit.create(CommunityService::class.java)

val communityModule = module {
    viewModel { CommunityViewModel(communityMembersQueryHandler = get()) }

    single { provideLogging() }
    single { provideHttpClient(get()) }
    single { provideRetrofit(get()) }
    single { provideCommunityService(get()) }

    single<LearningCommunityDatabase> {
        Room.databaseBuilder(
            androidContext(),
            LearningCommunityDatabase::class.java,
            "learning_community"
        ).build()
    }

    factory {
        get<LearningCommunityDatabase>().communityMemberDao()
    } bind CommunityMemberDAO::class
    factory {
        get<LearningCommunityDatabase>().connectionIdDao()
    } bind ConnectionIdDAO::class
    factory {
        get<LearningCommunityDatabase>().remoteKeyDao()
    } bind RemoteKeyDAO::class

    single {
        CommunityMembersQueryHandlerImpl(
            communityMemberDao = get(),
            connectionIdDao = get(),
            communityMemberMediator = get()
        )
    } bind CommunityMembersQueryHandler::class

    single {
        CommunityMemberMediator(
            database = get(),
            networkService = get(),
            communityMemberDao = get(),
            remoteKeyDao = get()
        )
    }
}