package app.documents.core.network.login

import app.documents.core.model.cloud.CloudPortal
import app.documents.core.network.login.owncloud.OwnCloudLoginDataSource
import app.documents.core.network.login.owncloud.OwnCloudLoginDataSourceImpl
import dagger.Module
import dagger.Provides
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import javax.inject.Qualifier

@Qualifier
annotation class LoginOkHttpClient

@Module
object LoginNetworkModule {

    @Provides
    fun provideLoginDataSource(
        json: Json,
        @LoginOkHttpClient okHttpClient: OkHttpClient,
        cloudPortal: CloudPortal?
    ): CloudLoginDataSource {
        return CloudLoginDataSourceImpl(json, okHttpClient, cloudPortal)
    }

    @Provides
    fun provideWebdavLoginDataSource(
        @LoginOkHttpClient okHttpClient: OkHttpClient
    ): WebdavLoginDataSource {
        return WebdavLoginDataSourceImpl(okHttpClient)
    }

    @Provides
    fun provideOwnCloudLoginDataSource(
        json: Json,
        @LoginOkHttpClient okHttpClient: OkHttpClient
    ): OwnCloudLoginDataSource {
        return OwnCloudLoginDataSourceImpl(json, okHttpClient)
    }
}