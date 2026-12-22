package com.trendyol.android.devtools.debugactionitem

import android.content.Context
import android.widget.Toast
import androidx.annotation.DrawableRes
import com.trendyol.android.devtools.debugmenu.DebugActionItem

class DummyClickDebugActionItem(
    private val context: Context,
    private val title: String,
    @DrawableRes icon: Int,
    type: DebugActionItem.Type = DebugActionItem.Type.LIST_ITEM,
    listOrder: Int? = null,
) : DebugActionItem.Clickable(
    text = title,
    iconDrawableRes = icon,
    description = "Tap to show a sample toast.",
    type = type,
    listOrder = listOrder,
) {

    override fun onClickItem() {
        val kind = if (type == DebugActionItem.Type.BADGE) "badge" else "item"
        Toast.makeText(context, "$title $kind clicked", Toast.LENGTH_SHORT).show()
    }
}
