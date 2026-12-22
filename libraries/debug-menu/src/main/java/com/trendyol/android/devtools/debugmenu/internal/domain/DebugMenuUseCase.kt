package com.trendyol.android.devtools.debugmenu.internal.domain

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.trendyol.android.devtools.debugmenu.DebugActionItem
import com.trendyol.android.devtools.debugmenu.internal.lifecycle.SingleLiveEvent

internal class DebugMenuUseCase {

    private val items: MutableList<DebugActionItem> = mutableListOf()
    private val debugActions: MutableLiveData<List<DebugActionItem>> = MutableLiveData(emptyList())
    private val updateItemLiveData: SingleLiveEvent<DebugActionItem> = SingleLiveEvent()

    fun getDebugActions(): LiveData<List<DebugActionItem>> = debugActions
    fun getUpdatedItem(): SingleLiveEvent<DebugActionItem> = updateItemLiveData

    fun addDebugActionItems(debugActions: List<DebugActionItem>) {
        items.addAll(debugActions)
        this.debugActions.postValue(items.sortedWith(compareBy(nullsLast<Int>()) { it.listOrder }))
    }

    fun onDebugActionItemClick(item: DebugActionItem.Clickable) {
        item.onClickItem()
    }

    fun onDebugActionItemChecked(item: DebugActionItem.Switchable, checked: Boolean) {
        item.lastState = checked
        item.onCheckboxStatusChanged(checked)
    }

    fun onDebugActionItemUpdated(debugActionItem: DebugActionItem) {
        if (items.any { it === debugActionItem }) {
            updateItemLiveData.postValue(debugActionItem)
        }
    }
}
