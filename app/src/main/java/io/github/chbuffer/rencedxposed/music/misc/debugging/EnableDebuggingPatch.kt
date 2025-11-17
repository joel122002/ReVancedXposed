package io.github.chbuffer.rencedxposed.music.misc.debugging

import io.github.chbuffer.rencedxposed.shared.misc.debugging.EnableDebugging
import io.github.chbuffer.rencedxposed.music.MusicHook
import io.github.chbuffer.rencedxposed.music.misc.settings.PreferenceScreen

fun MusicHook.EnableDebugging() {
    EnableDebugging(
        preferenceScreen = PreferenceScreen.MISC
    )
}
