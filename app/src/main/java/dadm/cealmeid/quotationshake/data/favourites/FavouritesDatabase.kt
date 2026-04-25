package dadm.cealmeid.quotationshake.data.favourites

import androidx.room.Database
import androidx.room.RoomDatabase
import dadm.cealmeid.quotationshake.data.favourites.model.DatabaseQuotationDto

@Database(entities = [DatabaseQuotationDto::class], version = 1, exportSchema = false)
abstract class FavouritesDatabase : RoomDatabase() {
    abstract fun favouritesDao(): FavouritesDao
}
