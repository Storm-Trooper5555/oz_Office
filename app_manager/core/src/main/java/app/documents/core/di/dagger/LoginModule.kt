package app.documents.core.di.dagger

import app.documents.core.account.AccountRepository
import app.documents.core.login.CloudLoginRepository
import app.documents.core.login.CloudLoginRepositoryImpl
import app.documents.core.login.LoginScope
import app.documents.core.login.OwnCloudLoginRepository
import app.documents.core.login.OwnCloudLoginRepositoryImpl
import app.documents.core.login.WebdavLoginRepository
import app.documents.core.login.WebdavLoginRepositoryImpl
import app.documents.core.model.cloud.CloudPortal
import app.documents.core.network.login.CloudLoginDataSource
import app.documents.core.network.login.LoginNetworkModule
import app.documents.core.network.login.WebdavLoginDataSource
import app.documents.core.network.login.owncloud.OwnCloudLoginDataSource
import dagger.Module
import dagger.Provides

@Module(includes = [LoginNetworkModule::class])
class LoginModule {

    @Provides
    @LoginScope
    fun provideLoginRepository(
        cloudPortal: CloudPortal?,
        cloudLoginDataSource: CloudLoginDataSource,
        accountRepository: AccountRepository,
        isGooglePlayServicesAvailable: Boolean
    ): CloudLoginRepository {
        return CloudLoginRepositoryImpl(
            cloudPortal,
            cloudLoginDataSource,
            accountRepository,
            isGooglePlayServicesAvailable
        )
    }

    @Provides
    @LoginScope
    fun provideWebdavLoginRepository(
        webdavLoginDataSource: WebdavLoginDataSource,
        ownCloudLoginDataSource: OwnCloudLoginDataSource,
        accountRepository: AccountRepository
    ): WebdavLoginRepository {
        return WebdavLoginRepositoryImpl(
            accountRepository,
            webdavLoginDataSource,
            ownCloudLoginDataSource
        )
    }

    @Provides
    @LoginScope
    fun provideOwnCloudLoginRepository(
        ownCloudLoginDataSource: OwnCloudLoginDataSource,
        accountRepository: AccountRepository
    ): OwnCloudLoginRepository {
        return OwnCloudLoginRepositoryImpl(
            accountRepository,
            ownCloudLoginDataSource
        )
    }
}