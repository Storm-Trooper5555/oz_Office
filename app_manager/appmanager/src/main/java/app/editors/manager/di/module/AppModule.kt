package app.editors.manager.di.module

import android.content.Context
import app.documents.core.model.cloud.CloudAccount
import app.documents.core.utils.FirebaseTool
import app.editors.manager.managers.tools.FilterManager
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
object AppModule {

    @Provides
    @Singleton
    fun provideFirebaseTool(
        context: Context,
        cloudAccount: CloudAccount?
    ): FirebaseTool {
        // FOSS stub: Firebase remote config removed, always allow coauthoring
        return object : FirebaseTool {
            override suspend fun isCoauthoring(): Boolean = true
            override suspend fun checkCoauthoring(sdkVersion: String?): Boolean = true
        }
    }

    @Provides
    @Singleton
    fun provideFilterManager(): FilterManager = FilterManager()
}
