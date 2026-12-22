package com.trendyol.android.devtools

import android.R.drawable
import android.app.Application
import com.trendyol.android.devtools.analyticslogger.AnalyticsLogger
import com.trendyol.android.devtools.debugactionitem.AnalyticsLoggerDebugActionItem
import com.trendyol.android.devtools.debugactionitem.DummyClickDebugActionItem
import com.trendyol.android.devtools.debugactionitem.DummySwitchDebugActionItem
import com.trendyol.android.devtools.debugmenu.DebugActionItem.Type.BADGE
import com.trendyol.android.devtools.debugmenu.DebugMenu
import com.trendyol.android.devtools.debugtoast.DebugToast
import com.trendyol.android.devtools.sharedprefmanager.SharedPrefManager
import com.trendyol.android.devtools.viewinspector.ViewInspector
import com.trendyol.devtools.deeplinklauncher.DeepLinkLauncher
import com.trendyol.devtools.environmentmanager.EnvironmentManager

class App : Application() {

    override fun onCreate() {
        super.onCreate()

        // Environment Manager
        EnvironmentManager.init(this)
        // Debug Menu
        initDebugMenu()

        // Analytics Logger
        AnalyticsLogger.init(this)

        // Configure JavaScript transformation function
        AnalyticsLogger.setEventTransformFunction(
            """
            function transform(data) {
                return data;
            }
            """.trimIndent(),
        )

        // View Inspector
        ViewInspector.init(this)

        // Debug Toast
        DebugToast.init(this)

        // DeepLink Launcher
        DeepLinkLauncher.init(this)
        applicationContext.assets.open("deepLinks.json").bufferedReader().use {
            val deepLinkData = it.readText()
            DeepLinkLauncher.importAppDeepLinks(deepLinkData)
        }

        // SharedPref Manager
        SharedPrefManager.init(this)
    }

    private fun initDebugMenu() {
        DebugMenu.init(this)
        DebugMenu.addDebugActionItems(
            listOf(
                DummyClickDebugActionItem(this, "API Responses", drawable.ic_dialog_email, listOrder = 2),
                AnalyticsLoggerDebugActionItem(),
                DummySwitchDebugActionItem(this, "Verbose Logs", drawable.ic_menu_edit),
                DummyClickDebugActionItem(this, "Cache Stats", drawable.ic_menu_sort_by_size),
                DummySwitchDebugActionItem(this, "Layout Bounds", drawable.ic_menu_crop),
                DummyClickDebugActionItem(this, "Session Info", drawable.ic_menu_myplaces),
                DummySwitchDebugActionItem(this, "Action Logger", drawable.ic_menu_agenda, type = BADGE, listOrder = 2),
                DummyClickDebugActionItem(this, "Request History", drawable.ic_menu_recent_history, type = BADGE),
                DummySwitchDebugActionItem(this, "Mock Data", drawable.ic_menu_gallery, type = BADGE),
                DummyClickDebugActionItem(this, "Feature Flags", drawable.ic_menu_manage, type = BADGE),
                DummySwitchDebugActionItem(
                    this,
                    "FPS Overlay",
                    drawable.ic_menu_view,
                    initialState = true,
                    type = BADGE,
                ),
                DummyClickDebugActionItem(this, "Device Info", drawable.ic_menu_info_details, type = BADGE),
                DummyClickDebugActionItem(this, "Crash Reports", drawable.ic_dialog_alert, type = BADGE),
            ),
        )
        DebugMenu.addDebugAction(
            DummySwitchDebugActionItem(
                this,
                title = "Network Logger",
                icon = drawable.ic_menu_send,
                initialState = true,
                type = BADGE,
                listOrder = 1,
            ),
        )
    }
}
