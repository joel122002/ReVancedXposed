package io.github.chbuffer.rencedxposed.youtube.layout.hide.shorts

import app.revanced.extension.youtube.patches.components.ShortsFilter
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.SwitchPreference
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook
import io.github.chbuffer.rencedxposed.youtube.misc.litho.filter.LithoFilter
import io.github.chbuffer.rencedxposed.youtube.misc.litho.filter.addLithoFilter
import io.github.chbuffer.rencedxposed.youtube.misc.settings.PreferenceScreen

fun YoutubeHook.HideShortsComponents() {
    dependsOn(::LithoFilter)

    PreferenceScreen.SHORTS.addPreferences(
        SwitchPreference("revanced_hide_shorts_home"),
        SwitchPreference("revanced_hide_shorts_search"),
        SwitchPreference("revanced_hide_shorts_subscriptions"),
        SwitchPreference("revanced_hide_shorts_history"),
        // TODO: revanced_shorts_player_screen
    )

    addLithoFilter(ShortsFilter())
}