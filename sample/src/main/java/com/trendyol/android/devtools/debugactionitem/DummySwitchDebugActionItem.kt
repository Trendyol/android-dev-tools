package com.trendyol.android.devtools.debugactionitem

import android.content.Context
import android.widget.Toast
import androidx.annotation.DrawableRes
import com.trendyol.android.devtools.debugmenu.DebugActionItem

class DummySwitchDebugActionItem(
    private val context: Context,
    private val title: String,
    @DrawableRes icon: Int,
    initialState: Boolean = false,
    type: DebugActionItem.Type = DebugActionItem.Type.LIST_ITEM,
    listOrder: Int? = null,
) : DebugActionItem.Switchable(
    text = title,
    iconDrawableRes = icon,
    description = if (type == DebugActionItem.Type.BADGE) {
        "Tap to toggle. Long press to click."
    } else {
        "Tap the row to click, or use the switch to toggle."
    },
    initialState = initialState,
    type = type,
    listOrder = listOrder,
) {

    private val kind = if (type == DebugActionItem.Type.BADGE) "badge" else "item"

    override fun onClickItem() {
        Toast.makeText(context, "$title $kind clicked", Toast.LENGTH_SHORT).show()
    }

    override fun onCheckboxStatusChanged(isChecked: Boolean) {
        val status = if (isChecked) "on" else "off"
        Toast.makeText(context, "$title $kind switched $status", Toast.LENGTH_SHORT).show()
    }
}
