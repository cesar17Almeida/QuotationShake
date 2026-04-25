package dadm.cealmeid.quotationshake.data.favourites

import dadm.cealmeid.quotationshake.domain.model.Quotation
import kotlinx.coroutines.flow.Flow

interface FavouritesRepository {
    suspend fun addFavouriteQuotation(quotation: Quotation)
    suspend fun deleteFavouriteQuotation(quotation: Quotation)
    fun getAllFavouriteQuotations(): Flow<List<Quotation>>
    fun getFavouriteQuotationById(id: String): Flow<Quotation?>
    suspend fun deleteAllFavouriteQuotations()
}
