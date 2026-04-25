package dadm.cealmeid.quotationshake.data.newquotation

import dadm.cealmeid.quotationshake.data.newquotation.model.RemoteQuotationDto
import retrofit2.Response

interface NewQuotationDataSource {
    suspend fun getQuotation(language: String): Response<RemoteQuotationDto>
}
