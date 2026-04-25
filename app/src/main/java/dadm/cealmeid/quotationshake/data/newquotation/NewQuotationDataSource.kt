package dadm.cealmeid.quotationshake.data.newquotation

import dadm.cealmeid.quotationshake.domain.model.Quotation

interface NewQuotationDataSource {
    suspend fun getQuotation(): Result<Quotation>
}
