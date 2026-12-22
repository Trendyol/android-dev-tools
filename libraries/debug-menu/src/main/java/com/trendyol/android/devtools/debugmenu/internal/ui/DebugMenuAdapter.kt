package com.trendyol.android.devtools.debugmenu.internal.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.AccessibilityDelegateCompat
import androidx.core.view.ViewCompat
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.AsyncDifferConfig
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.trendyol.android.devtools.debugmenu.DebugActionItem
import com.trendyol.android.devtools.debugmenu.R
import com.trendyol.android.devtools.debugmenu.databinding.DebugMenuBadgeBinding
import com.trendyol.android.devtools.debugmenu.databinding.DebugMenuItemBinding

internal class DebugMenuAdapter(
    private val type: DebugActionItem.Type,
) : ListAdapter<DebugMenuEntry, DebugMenuAdapter.DebugMenuViewHolder>(
    AsyncDifferConfig.Builder(DebugMenuItemDiffCallback()).build(),
) {

    lateinit var debugActionItemClickListener: (DebugActionItem.Clickable) -> Unit
    lateinit var debugActionItemSwitchChangedListener: (DebugActionItem.Switchable, Boolean) -> Unit

    private val colorIndices = (0 until COLOR_COUNT).let { indices ->
        if (type == DebugActionItem.Type.BADGE) indices.shuffled() else indices.toList()
    }

    fun submitItems(items: List<DebugActionItem>) {
        submitList(items.mapIndexed { index, item -> DebugMenuEntry(item, colorIndices[index % COLOR_COUNT]) })
    }

    fun refreshItem(item: DebugActionItem) {
        currentList.forEachIndexed { index, entry ->
            if (entry.item === item) notifyItemChanged(index)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DebugMenuViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (type) {
            DebugActionItem.Type.LIST_ITEM -> ListItemViewHolder(DebugMenuItemBinding.inflate(inflater, parent, false))
            DebugActionItem.Type.BADGE -> BadgeViewHolder(DebugMenuBadgeBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(holder: DebugMenuViewHolder, position: Int) {
        val entry = getItem(position)
        val colors = holder.itemView.resources.getIntArray(R.array.debug_menu_array_item_color)
        holder.bind(entry.item, colors[entry.colorIndex])
    }

    abstract class DebugMenuViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        abstract fun bind(item: DebugActionItem, color: Int)
    }

    private inner class ListItemViewHolder(
        private val binding: DebugMenuItemBinding,
    ) : DebugMenuViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val item = currentList.getOrNull(bindingAdapterPosition)?.item as? DebugActionItem.Clickable
                if (item != null) debugActionItemClickListener(item)
            }
        }

        override fun bind(item: DebugActionItem, color: Int) = with(binding) {
            debugMenuTextTitle.text = item.text
            debugMenuTextDescription.text = item.description
            debugMenuImageIcon.setImageResource(item.iconDrawableRes)
            debugMenuCardIcon.setCardBackgroundColor(color)

            val switchable = item as? DebugActionItem.Switchable
            debugMenuSwitch.setOnCheckedChangeListener(null)
            debugMenuSwitch.isVisible = switchable != null
            if (switchable != null) {
                debugMenuSwitch.isChecked = switchable.lastState
                debugMenuSwitch.setOnCheckedChangeListener { _, checked ->
                    if (bindingAdapterPosition != RecyclerView.NO_POSITION && checked != switchable.lastState) {
                        debugActionItemSwitchChangedListener(switchable, checked)
                    }
                }
            }
        }
    }

    private inner class BadgeViewHolder(
        private val binding: DebugMenuBadgeBinding,
    ) : DebugMenuViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                when (val item = currentList.getOrNull(bindingAdapterPosition)?.item) {
                    is DebugActionItem.Switchable -> {
                        debugActionItemSwitchChangedListener(item, !item.lastState)
                        binding.debugMenuBadgeRing.isActivated = item.lastState
                    }
                    is DebugActionItem.Clickable -> debugActionItemClickListener(item)
                    null -> Unit
                }
            }
            binding.root.setOnLongClickListener {
                val item = currentList.getOrNull(bindingAdapterPosition)?.item as? DebugActionItem.Switchable
                    ?: return@setOnLongClickListener false
                debugActionItemClickListener(item)
                true
            }
            ViewCompat.setAccessibilityDelegate(
                binding.root,
                object : AccessibilityDelegateCompat() {
                    override fun onInitializeAccessibilityNodeInfo(host: View, info: AccessibilityNodeInfoCompat) {
                        super.onInitializeAccessibilityNodeInfo(host, info)
                        if (binding.debugMenuBadgeRing.isVisible) {
                            info.className = android.widget.Switch::class.java.name
                            info.isCheckable = true
                            info.isChecked = binding.debugMenuBadgeRing.isActivated
                        }
                    }
                },
            )
        }

        override fun bind(item: DebugActionItem, color: Int) = with(binding) {
            debugMenuBadgeTitle.text = item.text
            root.contentDescription = listOfNotNull(item.text, item.description).joinToString(". ")
            debugMenuBadgeIcon.setImageResource(item.iconDrawableRes)
            debugMenuBadgeCard.setCardBackgroundColor(color)

            val switchable = item as? DebugActionItem.Switchable
            root.isLongClickable = switchable != null
            debugMenuBadgeRing.isVisible = switchable != null
            debugMenuBadgeRing.isActivated = switchable?.lastState == true
        }
    }

    companion object {

        private const val COLOR_COUNT = 14
    }
}
