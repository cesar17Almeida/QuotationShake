package dadm.cealmeid.quotationshake.data.newquotation

import dadm.cealmeid.quotationshake.domain.model.Quotation

interface NewQuotationRepository {
    suspend fun getNewQuotation(): Result<Quotation>
}
