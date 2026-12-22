package com.trendyol.android.devtools.debugmenu.internal.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.trendyol.android.devtools.debugmenu.DebugActionItem
import com.trendyol.android.devtools.debugmenu.internal.domain.DebugMenuUseCase
import com.trendyol.android.devtools.debugmenu.internal.lifecycle.SingleLiveEvent

internal class DebugMenuViewModel constructor(private val debugMenuUseCase: DebugMenuUseCase) : ViewModel() {

    fun getDebugActions(): LiveData<List<DebugActionItem>> = debugMenuUseCase.getDebugActions()

    fun getUpdatedItem(): SingleLiveEvent<DebugActionItem> = debugMenuUseCase.getUpdatedItem()

    fun onDebugActionItemClick(item: DebugActionItem.Clickable) {
        debugMenuUseCase.onDebugActionItemClick(item)
    }

    fun onDebugActionItemChecked(item: DebugActionItem.Switchable, checked: Boolean) {
        debugMenuUseCase.onDebugActionItemChecked(item, checked)
    }
}
