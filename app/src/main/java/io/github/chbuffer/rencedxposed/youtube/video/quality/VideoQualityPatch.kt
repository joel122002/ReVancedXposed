package io.github.chbuffer.rencedxposed.youtube.video.quality

import app.revanced.extension.shared.settings.preference.NoTitlePreferenceCategory
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.BasePreference
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.PreferenceCategory
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.PreferenceScreenPreference
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook
import io.github.chbuffer.rencedxposed.youtube.misc.settings.PreferenceScreen

val settingsMenuVideoQualityGroup = mutableSetOf<BasePreference>()

fun YoutubeHook.VideoQuality() {
    dependsOn(
        ::RememberVideoQuality,
        ::AdvancedVideoQualityMenu,
        ::VideoQualityDialogButton
    )

    PreferenceScreen.VIDEO.addPreferences(
        // Keep the preferences organized together.
        PreferenceCategory(
            key = "revanced_01_video_key", // Dummy key to force the quality preferences first.
            titleKey = null,
            sorting = PreferenceScreenPreference.Sorting.UNSORTED,
            tag = NoTitlePreferenceCategory::class.java,
            preferences = settingsMenuVideoQualityGroup
        )
    )
}