package dadm.cealmeid.quotationshake.data.newquotation

import dadm.cealmeid.quotationshake.data.newquotation.model.toDomain
import dadm.cealmeid.quotationshake.data.settings.SettingsDataSourceImpl
import dadm.cealmeid.quotationshake.data.settings.SettingsRepository
import dadm.cealmeid.quotationshake.domain.model.Quotation
import dadm.cealmeid.quotationshake.utils.NoInternetException
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class NewQuotationRepositoryImpl @Inject constructor(
    private val newQuotationDataSource: NewQuotationDataSource,
    private val connectivityChecker: ConnectivityChecker,
    settingsRepository: SettingsRepository
) : NewQuotationRepository {

    private var language: String = SettingsDataSourceImpl.DEFAULT_LANGUAGE

    init {
        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
            settingsRepository.getLanguage().collect { languageCode ->
                language = languageCode.ifEmpty { SettingsDataSourceImpl.DEFAULT_LANGUAGE }
            }
        }
    }

    override suspend fun getNewQuotation(): Result<Quotation> {
        if (!connectivityChecker.isConnectionAvailable()) {
            return Result.failure(NoInternetException())
        }
        return newQuotationDataSource.getQuotation(language).toDomain()
    }
}
