package dadm.cealmeid.quotationshake.data.favourites

import dadm.cealmeid.quotationshake.data.favourites.model.DatabaseQuotationDto
import kotlinx.coroutines.flow.Flow

interface FavouritesDataSource {
    suspend fun addFavouriteQuotation(quotation: DatabaseQuotationDto)
    suspend fun deleteFavouriteQuotation(quotation: DatabaseQuotationDto)
    fun getAllFavouriteQuotations(): Flow<List<DatabaseQuotationDto>>
    fun getFavouriteQuotationById(id: String): Flow<DatabaseQuotationDto?>
    suspend fun deleteAllFavouriteQuotations()
}
