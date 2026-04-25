package dadm.cealmeid.quotationshake.ui.newquotation

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import dadm.cealmeid.quotationshake.R
import dadm.cealmeid.quotationshake.databinding.FragmentNewQuotationBinding
import kotlinx.coroutines.launch

class NewQuotationFragment : Fragment(R.layout.fragment_new_quotation) {

    private var _binding: FragmentNewQuotationBinding? = null
    private val binding get() = _binding!!

    private val viewModel: NewQuotationViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentNewQuotationBinding.bind(view)

        binding.swipeToRefresh.setOnRefreshListener {
            viewModel.getNewQuotation()
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.userName.collect { userName ->
                        binding.tvGreetings.text =
                            getString(R.string.greetings, userName.ifEmpty { getString(R.string.anonymous) })
                    }
                }
                launch {
                    viewModel.quotation.collect { quotation ->
                        if (quotation != null) {
                            binding.tvGreetings.isVisible = false
                            binding.tvQuotationText.text = quotation.text
                            binding.tvQuotationAuthor.text =
                                quotation.author.ifEmpty { getString(R.string.anonymous) }
                        }
                    }
                }
                launch {
                    viewModel.isLoading.collect { isLoading ->
                        binding.swipeToRefresh.isRefreshing = isLoading
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
