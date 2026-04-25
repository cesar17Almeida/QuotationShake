package dadm.cealmeid.quotationshake.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dadm.cealmeid.quotationshake.data.favourites.FavouritesDataSource
import dadm.cealmeid.quotationshake.data.favourites.FavouritesDataSourceImpl
import dadm.cealmeid.quotationshake.data.favourites.FavouritesRepository
import dadm.cealmeid.quotationshake.data.favourites.FavouritesRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
abstract class FavouritesBinderModule {

    @Binds
    abstract fun bindFavouritesDataSource(
        favouritesDataSourceImpl: FavouritesDataSourceImpl
    ): FavouritesDataSource

    @Binds
    abstract fun bindFavouritesRepository(
        favouritesRepositoryImpl: FavouritesRepositoryImpl
    ): FavouritesRepository
}
