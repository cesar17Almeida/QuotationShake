package dadm.cealmeid.quotationshake.ui.favourites

import androidx.lifecycle.ViewModel
import dadm.cealmeid.quotationshake.domain.model.Quotation
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class FavouritesViewModel @Inject constructor() : ViewModel() {

    private val _favouriteQuotations = MutableStateFlow(getFavoriteQuotations())
    val favouriteQuotations: StateFlow<List<Quotation>> = _favouriteQuotations.asStateFlow()

    val isDeleteAllMenuVisible: StateFlow<Boolean> = favouriteQuotations.map { list ->
        list.isNotEmpty()
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = true
    )

    private fun getFavoriteQuotations(): List<Quotation> {
        val list = mutableListOf<Quotation>()
        list.add(Quotation(id = "famous", text = "Imagination is more important than knowledge.", author = "Albert Einstein"))
        list.add(Quotation(id = "anon", text = "This is an anonymous quotation", author = "Anonymous"))
        for (i in 1..18) {
            val num = (0..99).random()
            list.add(
                Quotation(
                    id = "$num",
                    text = "Quotation text #$num",
                    author = "Author #$num"
                )
            )
        }
        return list
    }

    fun deleteAllQuotations() {
        _favouriteQuotations.value = emptyList()
    }

    fun deleteQuotationAtPosition(position: Int) {
        val currentList = _favouriteQuotations.value
        if (position in currentList.indices) {
            _favouriteQuotations.value = currentList.minus(currentList[position])
        }
    }
}
