package dadm.cealmeid.quotationshake.data.newquotation

import dadm.cealmeid.quotationshake.domain.model.Quotation
import java.io.IOException
import javax.inject.Inject

class NewQuotationDataSourceImpl @Inject constructor() : NewQuotationDataSource {

    override suspend fun getQuotation(): Result<Quotation> {
        return if ((1..10).random() == 1) {
            Result.failure(IOException())
        } else {
            val num = (0..99).random()
            Result.success(
                Quotation(
                    id = "$num",
                    text = "Quotation text #$num",
                    author = "Author #$num"
                )
            )
        }
    }
}
