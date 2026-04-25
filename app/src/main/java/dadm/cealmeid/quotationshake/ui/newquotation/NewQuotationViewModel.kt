package dadm.cealmeid.quotationshake.ui.newquotation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dadm.cealmeid.quotationshake.data.favourites.FavouritesRepository
import dadm.cealmeid.quotationshake.data.newquotation.NewQuotationRepository
import dadm.cealmeid.quotationshake.data.settings.SettingsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import dadm.cealmeid.quotationshake.domain.model.Quotation
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NewQuotationViewModel @Inject constructor(
    private val newQuotationRepository: NewQuotationRepository,
    private val favouritesRepository: FavouritesRepository,
    settingsRepository: SettingsRepository
) : ViewModel() {

    val userName: StateFlow<String> = settingsRepository.getUserName().stateIn(
        scope = viewModelScope,
        initialValue = "",
        started = SharingStarted.WhileSubscribed()
    )

    private val _quotation = MutableStateFlow<Quotation?>(null)
    val quotation: StateFlow<Quotation?> = _quotation.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isFabVisible = MutableStateFlow(false)
    val isFabVisible: StateFlow<Boolean> = _isFabVisible.asStateFlow()

    private val _error = MutableStateFlow<Throwable?>(null)
    val error: StateFlow<Throwable?> = _error.asStateFlow()

    fun getNewQuotation() {
        _isLoading.value = true
        viewModelScope.launch {
            newQuotationRepository.getNewQuotation().fold(
                onSuccess = { quotation ->
                    _quotation.value = quotation
                    _isFabVisible.value = true
                },
                onFailure = { throwable ->
                    _error.value = throwable
                }
            )
            _isLoading.value = false
        }
    }

    fun resetError() {
        _error.value = null
    }

    fun addToFavourites() {
        viewModelScope.launch {
            _quotation.value?.let { quotation ->
                favouritesRepository.addFavouriteQuotation(quotation)
            }
            _isFabVisible.value = false
        }
    }
}
