package dadm.cealmeid.quotationshake.data.favourites

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import dadm.cealmeid.quotationshake.data.favourites.FavouritesContract.QuotationTable.COLUMN_ID
import dadm.cealmeid.quotationshake.data.favourites.FavouritesContract.QuotationTable.TABLE_NAME
import dadm.cealmeid.quotationshake.data.favourites.model.DatabaseQuotationDto
import kotlinx.coroutines.flow.Flow

@Dao
interface FavouritesDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addQuotation(quotation: DatabaseQuotationDto)

    @Delete
    suspend fun deleteQuotation(quotation: DatabaseQuotationDto)

    @Query("SELECT * FROM $TABLE_NAME")
    fun getAllQuotations(): Flow<List<DatabaseQuotationDto>>

    @Query("SELECT * FROM $TABLE_NAME WHERE $COLUMN_ID = :id")
    fun getQuotationById(id: String): Flow<DatabaseQuotationDto?>

    @Query("DELETE FROM $TABLE_NAME")
    suspend fun deleteAllQuotations()
}
