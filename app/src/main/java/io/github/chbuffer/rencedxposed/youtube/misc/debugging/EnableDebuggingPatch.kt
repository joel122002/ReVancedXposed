package io.github.chbuffer.rencedxposed.youtube.misc.debugging

import io.github.chbuffer.rencedxposed.shared.misc.debugging.EnableDebugging
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.SwitchPreference
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook
import io.github.chbuffer.rencedxposed.youtube.misc.settings.PreferenceScreen

fun YoutubeHook.EnableDebugging() {
    EnableDebugging(
        preferenceScreen = PreferenceScreen.MISC,
        additionalDebugPreferences = listOf(SwitchPreference("revanced_debug_protobuffer"))
    )
}
