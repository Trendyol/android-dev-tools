package com.trendyol.android.devtools.debugmenu.internal.ui

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.trendyol.android.devtools.debugmenu.DebugActionItem
import com.trendyol.android.devtools.debugmenu.R
import com.trendyol.android.devtools.debugmenu.databinding.DebugMenuFragmentBinding
import com.trendyol.android.devtools.debugmenu.internal.di.DebugMenuKoinComponent
import com.trendyol.android.devtools.debugmenu.internal.ext.viewBinding
import com.trendyol.android.devtools.debugmenu.internal.ui.DebugMenuActivity.Companion.KEY_TITLE
import embedded.koin.androidx.viewmodel.ext.android.viewModel

internal class DebugMenuFragment : Fragment(R.layout.debug_menu_fragment), DebugMenuKoinComponent {

    private val binding: DebugMenuFragmentBinding by viewBinding(DebugMenuFragmentBinding::bind)
    private val viewModel: DebugMenuViewModel by viewModel()
    private val listAdapter = DebugMenuAdapter(DebugActionItem.Type.LIST_ITEM)
    private val badgeAdapter = DebugMenuAdapter(DebugActionItem.Type.BADGE)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        observeViewModel()
        initializeRecyclerView()

        binding.toolbarDebugMenu.title = requireArguments().getString(KEY_TITLE)
    }

    private fun observeViewModel() {
        viewModel.getDebugActions().observe(viewLifecycleOwner, ::renderDebugActions)
        viewModel.getUpdatedItem().observe(viewLifecycleOwner, ::renderUpdate)
    }

    private fun initializeRecyclerView() {
        binding.recyclerViewDebugMenu.adapter = listAdapter
        binding.recyclerViewBadges.adapter = badgeAdapter
        for (adapter in listOf(listAdapter, badgeAdapter)) {
            adapter.debugActionItemClickListener = viewModel::onDebugActionItemClick
            adapter.debugActionItemSwitchChangedListener = viewModel::onDebugActionItemChecked
        }
    }

    private fun renderDebugActions(debugActions: List<DebugActionItem>) {
        val (badges, listItems) = debugActions.partition { it.type == DebugActionItem.Type.BADGE }
        binding.recyclerViewBadges.isVisible = badges.isNotEmpty()
        badgeAdapter.submitItems(badges)
        listAdapter.submitItems(listItems)
    }

    private fun renderUpdate(item: DebugActionItem) {
        val adapter = if (item.type == DebugActionItem.Type.BADGE) badgeAdapter else listAdapter
        binding.root.post { adapter.refreshItem(item) }
    }

    companion object {

        fun newInstance(title: String): DebugMenuFragment {
            return DebugMenuFragment().apply {
                arguments = bundleOf(KEY_TITLE to title)
            }
        }
    }
}
