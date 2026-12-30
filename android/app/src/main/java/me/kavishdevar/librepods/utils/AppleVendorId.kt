package me.kavishdevar.librepods.utils

import android.content.Context
import me.kavishdevar.librepods.data.XposedRemotePrefProvider

private const val SYSTEM_FEATURE = "me.kavishdevar.librepods.apple_vendor_id"

object AppleVendorId {
    private var providedBySystem = false

    fun init(context: Context) {
        providedBySystem = context.packageManager.hasSystemFeature(SYSTEM_FEATURE)
    }

    fun isActive(): Boolean =
        providedBySystem || XposedRemotePrefProvider.create().getBoolean("vendor_id_hook", false)
}
