package com.trendyol.android.devtools.debugmenu.internal.ui

import androidx.recyclerview.widget.DiffUtil
import com.trendyol.android.devtools.debugmenu.DebugActionItem

internal data class DebugMenuEntry(val item: DebugActionItem, val colorIndex: Int)

internal class DebugMenuItemDiffCallback : DiffUtil.ItemCallback<DebugMenuEntry>() {

    override fun areItemsTheSame(oldItem: DebugMenuEntry, newItem: DebugMenuEntry): Boolean {
        return oldItem.item === newItem.item
    }

    override fun areContentsTheSame(oldItem: DebugMenuEntry, newItem: DebugMenuEntry): Boolean {
        return oldItem.colorIndex == newItem.colorIndex
    }
}
