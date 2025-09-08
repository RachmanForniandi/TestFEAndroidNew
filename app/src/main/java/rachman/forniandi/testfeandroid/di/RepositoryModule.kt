package rachman.forniandi.testfeandroid.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import rachman.forniandi.testfeandroid.data.RemoteSourceData
import rachman.forniandi.testfeandroid.repositories.ListUserRepository
import rachman.forniandi.testfeandroid.repositories.ListUserRepositoryImpl
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideListUserRepository(
        remoteSourceData: RemoteSourceData
    ): ListUserRepository {
        return ListUserRepositoryImpl(remoteSourceData)
    }

}