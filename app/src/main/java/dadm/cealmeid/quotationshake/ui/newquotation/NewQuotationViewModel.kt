package dadm.cealmeid.quotationshake.ui.newquotation

import androidx.lifecycle.ViewModel
import dadm.cealmeid.quotationshake.domain.model.Quotation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class NewQuotationViewModel @Inject constructor() : ViewModel() {

    private val _userName = MutableStateFlow(getUserName())
    val userName: StateFlow<String> = _userName.asStateFlow()

    private val _quotation = MutableStateFlow<Quotation?>(null)
    val quotation: StateFlow<Quotation?> = _quotation.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _isFabVisible = MutableStateFlow(false)
    val isFabVisible: StateFlow<Boolean> = _isFabVisible.asStateFlow()

    private fun getUserName(): String {
        return setOf("Alice", "Bob", "Charlie", "David", "Emma", "").random()
    }

    fun getNewQuotation() {
        _isLoading.value = true
        val num = (0..99).random()
        _quotation.value = Quotation(
            id = "$num",
            text = "Quotation text #$num",
            author = "Author #$num"
        )
        _isLoading.value = false
        _isFabVisible.value = true
    }

    fun addToFavourites() {
        _isFabVisible.value = false
    }
}
