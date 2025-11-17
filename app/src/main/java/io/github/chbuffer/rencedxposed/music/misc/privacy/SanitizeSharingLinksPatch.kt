package io.github.chbuffer.rencedxposed.music.misc.privacy

import io.github.chbuffer.rencedxposed.shared.misc.privacy.SanitizeSharingLinks
import io.github.chbuffer.rencedxposed.music.MusicHook
import io.github.chbuffer.rencedxposed.music.misc.settings.PreferenceScreen

fun MusicHook.SanitizeSharingLinks() {
    SanitizeSharingLinks(
        preferenceScreen = PreferenceScreen.MISC,
        replaceMusicLinksWithYouTube = true
    )
}