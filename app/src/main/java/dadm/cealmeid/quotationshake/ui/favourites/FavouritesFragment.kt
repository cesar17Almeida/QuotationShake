package dadm.cealmeid.quotationshake.ui.favourites

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import dadm.cealmeid.quotationshake.R
import dadm.cealmeid.quotationshake.databinding.FragmentFavouritesBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class FavouritesFragment : Fragment(R.layout.fragment_favourites), MenuProvider {

    private var _binding: FragmentFavouritesBinding? = null
    private val binding get() = _binding!!

    private val viewModel: FavouritesViewModel by activityViewModels()

    private var isDeleteAllVisible = true

    private val touchHelper = ItemTouchHelper(
        object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.END) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun isLongPressDragEnabled(): Boolean = false

            override fun isItemViewSwipeEnabled(): Boolean = true

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                viewModel.deleteQuotationAtPosition(viewHolder.adapterPosition)
            }
        }
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentFavouritesBinding.bind(view)

        requireActivity().addMenuProvider(this, viewLifecycleOwner, Lifecycle.State.RESUMED)

        val adapter = QuotationListAdapter { author ->
            openAuthorInformation(author)
        }
        binding.recyclerView.adapter = adapter
        touchHelper.attachToRecyclerView(binding.recyclerView)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.favouriteQuotations.collect { list ->
                        adapter.submitList(list)
                    }
                }
                launch {
                    viewModel.isDeleteAllMenuVisible.collect { visible ->
                        isDeleteAllVisible = visible
                        requireActivity().invalidateMenu()
                    }
                }
            }
        }
    }

    private fun openAuthorInformation(author: String) {
        if (author == ANONYMOUS_AUTHOR || author == getString(R.string.anonymous)) {
            Snackbar.make(binding.root, R.string.anonymous_author_information_unavailable, Snackbar.LENGTH_SHORT).show()
            return
        }

        val uri = Uri.parse("https://en.wikipedia.org/wiki/Special:Search")
            .buildUpon()
            .appendQueryParameter("search", author)
            .build()
        try {
            startActivity(Intent(Intent.ACTION_VIEW, uri))
        } catch (_: ActivityNotFoundException) {
            Snackbar.make(binding.root, R.string.action_view_unavailable, Snackbar.LENGTH_SHORT).show()
        }
    }

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menuInflater.inflate(R.menu.menu_favourites, menu)
    }

    override fun onPrepareMenu(menu: Menu) {
        menu.findItem(R.id.deleteAllDialogFragment)?.isVisible = isDeleteAllVisible
    }

    override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
        return if (menuItem.itemId == R.id.deleteAllDialogFragment) {
            findNavController().navigate(R.id.deleteAllDialogFragment)
            true
        } else {
            false
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ANONYMOUS_AUTHOR = "Anonymous"
    }
}
