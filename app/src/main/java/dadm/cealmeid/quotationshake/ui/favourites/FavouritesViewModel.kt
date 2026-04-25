package dadm.cealmeid.quotationshake.ui.favourites

import androidx.lifecycle.ViewModel
import dadm.cealmeid.quotationshake.data.favourites.FavouritesRepository
import dadm.cealmeid.quotationshake.domain.model.Quotation
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class FavouritesViewModel @Inject constructor(
    private val favouritesRepository: FavouritesRepository
) : ViewModel() {

    val favouriteQuotations: StateFlow<List<Quotation>> =
        favouritesRepository.getAllFavouriteQuotations().stateIn(
            scope = viewModelScope,
            initialValue = listOf(),
            started = SharingStarted.WhileSubscribed()
        )

    val isDeleteAllMenuVisible: StateFlow<Boolean> = favouriteQuotations.map { list ->
        list.isNotEmpty()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = true
    )

    fun deleteAllQuotations() {
        viewModelScope.launch {
            favouritesRepository.deleteAllFavouriteQuotations()
        }
    }

    fun deleteQuotationAtPosition(position: Int) {
        val currentList = favouriteQuotations.value
        if (position in currentList.indices) {
            viewModelScope.launch {
                favouritesRepository.deleteFavouriteQuotation(currentList[position])
            }
        }
    }
}
