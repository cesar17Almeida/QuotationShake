package dadm.cealmeid.quotationshake.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dadm.cealmeid.quotationshake.data.favourites.FavouritesContract
import dadm.cealmeid.quotationshake.data.favourites.FavouritesDao
import dadm.cealmeid.quotationshake.data.favourites.FavouritesDatabase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FavouritesProviderModule {

    @Provides
    @Singleton
    fun provideFavouritesDatabase(
        @ApplicationContext context: Context
    ): FavouritesDatabase {
        return Room.databaseBuilder(
            context,
            FavouritesDatabase::class.java,
            FavouritesContract.DATABASE_NAME
        ).build()
    }

    @Provides
    fun provideFavouritesDao(favouritesDatabase: FavouritesDatabase): FavouritesDao {
        return favouritesDatabase.favouritesDao()
    }
}
