package rachman.forniandi.cryptonews.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import rachman.forniandi.testfeandroidnew.domain.ListUserDataInteractor
import rachman.forniandi.testfeandroidnew.domain.usecase.ListUserUseCase
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun provideListUserUseCase(listUserDataInteractor: ListUserDataInteractor): ListUserUseCase
}