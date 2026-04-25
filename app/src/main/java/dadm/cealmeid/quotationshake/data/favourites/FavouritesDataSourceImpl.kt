package dadm.cealmeid.quotationshake.data.favourites

import dadm.cealmeid.quotationshake.data.favourites.model.DatabaseQuotationDto
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class FavouritesDataSourceImpl @Inject constructor(
    private val favouritesDao: FavouritesDao
) : FavouritesDataSource {

    override suspend fun addFavouriteQuotation(quotation: DatabaseQuotationDto) {
        favouritesDao.addQuotation(quotation)
    }

    override suspend fun deleteFavouriteQuotation(quotation: DatabaseQuotationDto) {
        favouritesDao.deleteQuotation(quotation)
    }

    override fun getAllFavouriteQuotations(): Flow<List<DatabaseQuotationDto>> {
        return favouritesDao.getAllQuotations()
    }

    override fun getFavouriteQuotationById(id: String): Flow<DatabaseQuotationDto?> {
        return favouritesDao.getQuotationById(id)
    }

    override suspend fun deleteAllFavouriteQuotations() {
        favouritesDao.deleteAllQuotations()
    }
}
