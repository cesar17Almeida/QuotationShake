package dadm.cealmeid.quotationshake.ui.newquotation

import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import androidx.core.view.MenuProvider
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import dadm.cealmeid.quotationshake.R
import dadm.cealmeid.quotationshake.databinding.FragmentNewQuotationBinding
import com.google.android.material.snackbar.Snackbar
import dadm.cealmeid.quotationshake.utils.NoInternetException
import java.io.IOException
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class NewQuotationFragment : Fragment(R.layout.fragment_new_quotation), MenuProvider {

    private var _binding: FragmentNewQuotationBinding? = null
    private val binding get() = _binding!!

    private val viewModel: NewQuotationViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentNewQuotationBinding.bind(view)

        requireActivity().addMenuProvider(this, viewLifecycleOwner, Lifecycle.State.RESUMED)

        binding.swipeToRefresh.setOnRefreshListener {
            viewModel.getNewQuotation()
        }

        binding.fabAddFavourite.setOnClickListener {
            viewModel.addToFavourites()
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
                launch {
                    viewModel.isFabVisible.collect { isVisible ->
                        binding.fabAddFavourite.isVisible = isVisible
                    }
                }
                launch {
                    viewModel.error.collect { throwable ->
                        if (throwable != null) {
                            Snackbar.make(
                                binding.root,
                                getErrorMessage(throwable),
                                Snackbar.LENGTH_SHORT
                            ).show()
                            viewModel.resetError()
                        }
                    }
                }
            }
        }
    }

    private fun getErrorMessage(throwable: Throwable): Int {
        return when (throwable) {
            is NoInternetException -> R.string.error_no_internet
            is IOException -> R.string.error_getting_quotation
            else -> R.string.error_unexpected
        }
    }

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menuInflater.inflate(R.menu.menu_new_quotation, menu)
    }

    override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
        return if (menuItem.itemId == R.id.action_refresh) {
            viewModel.getNewQuotation()
            true
        } else {
            false
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
