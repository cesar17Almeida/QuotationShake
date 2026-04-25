package dadm.cealmeid.quotationshake.data.newquotation.model

import dadm.cealmeid.quotationshake.domain.model.Quotation
import retrofit2.Response
import java.io.IOException

fun RemoteQuotationDto.toDomain() = Quotation(
    id = quoteLink,
    text = quoteText,
    author = quoteAuthor
)

fun Response<RemoteQuotationDto>.toDomain(): Result<Quotation> {
    return if (isSuccessful) {
        body()?.let { dto ->
            Result.success(dto.toDomain())
        } ?: Result.failure(IOException())
    } else {
        Result.failure(IOException())
    }
}
