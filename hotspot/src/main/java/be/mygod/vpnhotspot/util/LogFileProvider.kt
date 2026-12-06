package be.mygod.vpnhotspot.util

import androidx.core.content.FileProvider

/** Distinct FileProvider class so merge with the host app's FileProvider succeeds. */
class LogFileProvider : FileProvider()
