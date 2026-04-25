package dadm.cealmeid.quotationshake.ui.favourites

import androidx.lifecycle.ViewModel
import dadm.cealmeid.quotationshake.domain.model.Quotation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FavouritesViewModel : ViewModel() {

    private val _favouriteQuotations = MutableStateFlow(getFavoriteQuotations())
    val favouriteQuotations: StateFlow<List<Quotation>> = _favouriteQuotations.asStateFlow()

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
}
