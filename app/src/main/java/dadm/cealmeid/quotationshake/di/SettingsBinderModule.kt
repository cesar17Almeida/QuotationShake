package dadm.cealmeid.quotationshake.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dadm.cealmeid.quotationshake.data.settings.SettingsDataSource
import dadm.cealmeid.quotationshake.data.settings.SettingsDataSourceImpl
import dadm.cealmeid.quotationshake.data.settings.SettingsRepository
import dadm.cealmeid.quotationshake.data.settings.SettingsRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
abstract class SettingsBinderModule {

    @Binds
    abstract fun bindSettingsDataSource(
        settingsDataSourceImpl: SettingsDataSourceImpl
    ): SettingsDataSource

    @Binds
    abstract fun bindSettingsRepository(
        settingsRepositoryImpl: SettingsRepositoryImpl
    ): SettingsRepository
}
