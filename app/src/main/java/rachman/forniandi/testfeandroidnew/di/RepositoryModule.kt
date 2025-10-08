package rachman.forniandi.testfeandroidnew.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import rachman.forniandi.testfeandroidnew.data.RemoteSourceData
import rachman.forniandi.testfeandroidnew.repositories.ListUserRepository
import rachman.forniandi.testfeandroidnew.repositories.ListUserRepositoryImpl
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