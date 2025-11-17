package io.github.chbuffer.rencedxposed.youtube.misc.privacy

import io.github.chbuffer.rencedxposed.shared.misc.privacy.SanitizeSharingLinks
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook
import io.github.chbuffer.rencedxposed.youtube.misc.settings.PreferenceScreen

fun YoutubeHook.SanitizeSharingLinks() {
    SanitizeSharingLinks(preferenceScreen = PreferenceScreen.MISC)
}