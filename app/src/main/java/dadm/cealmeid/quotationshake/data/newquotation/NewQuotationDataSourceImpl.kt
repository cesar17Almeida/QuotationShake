package dadm.cealmeid.quotationshake.data.newquotation

import dadm.cealmeid.quotationshake.data.newquotation.model.RemoteQuotationDto
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.ResponseBody.Companion.toResponseBody
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.http.Query
import javax.inject.Inject

class NewQuotationDataSourceImpl @Inject constructor(
    retrofit: Retrofit
) : NewQuotationDataSource {

    private val retrofitQuotationService =
        retrofit.create(NewQuotationRetrofit::class.java)

    override suspend fun getQuotation(language: String): Response<RemoteQuotationDto> {
        return try {
            retrofitQuotationService.getQuotation(language)
        } catch (e: Exception) {
            Response.error(
                400,
                e.toString().toResponseBody("text/plain".toMediaTypeOrNull())
            )
        }
    }

    interface NewQuotationRetrofit {
        @GET("api/1.0/?method=getQuote&format=json")
        suspend fun getQuotation(@Query("lang") language: String): Response<RemoteQuotationDto>
    }
}
