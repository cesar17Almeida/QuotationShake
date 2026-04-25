package dadm.cealmeid.quotationshake.data.favourites

import dadm.cealmeid.quotationshake.data.favourites.model.toDatabaseDto
import dadm.cealmeid.quotationshake.data.favourites.model.toDomain
import dadm.cealmeid.quotationshake.domain.model.Quotation
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavouritesRepositoryImpl @Inject constructor(
    private val favouritesDataSource: FavouritesDataSource
) : FavouritesRepository {

    override suspend fun addFavouriteQuotation(quotation: Quotation) {
        favouritesDataSource.addFavouriteQuotation(quotation.toDatabaseDto())
    }

    override suspend fun deleteFavouriteQuotation(quotation: Quotation) {
        favouritesDataSource.deleteFavouriteQuotation(quotation.toDatabaseDto())
    }

    override fun getAllFavouriteQuotations(): Flow<List<Quotation>> {
        return favouritesDataSource.getAllFavouriteQuotations().map { quotations ->
            quotations.map { quotation -> quotation.toDomain() }
        }
    }

    override fun getFavouriteQuotationById(id: String): Flow<Quotation?> {
        return favouritesDataSource.getFavouriteQuotationById(id).map { quotation ->
            quotation?.toDomain()
        }
    }

    override suspend fun deleteAllFavouriteQuotations() {
        favouritesDataSource.deleteAllFavouriteQuotations()
    }
}
