package dadm.cealmeid.quotationshake.data.newquotation

import dadm.cealmeid.quotationshake.data.newquotation.model.toDomain
import dadm.cealmeid.quotationshake.domain.model.Quotation
import dadm.cealmeid.quotationshake.utils.NoInternetException
import javax.inject.Inject

class NewQuotationRepositoryImpl @Inject constructor(
    private val newQuotationDataSource: NewQuotationDataSource,
    private val connectivityChecker: ConnectivityChecker
) : NewQuotationRepository {

    override suspend fun getNewQuotation(): Result<Quotation> {
        if (!connectivityChecker.isConnectionAvailable()) {
            return Result.failure(NoInternetException())
        }
        return newQuotationDataSource.getQuotation(arrayOf("en", "ru", "xx").random()).toDomain()
    }
}
