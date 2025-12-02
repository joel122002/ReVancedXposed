package io.github.chbuffer.rencedxposed.youtube.video.speed

import io.github.chbuffer.rencedxposed.youtube.video.speed.button.PlaybackSpeedButton
import io.github.chbuffer.rencedxposed.youtube.video.speed.custom.CustomPlaybackSpeed
import io.github.chbuffer.rencedxposed.youtube.video.speed.remember.RememberPlaybackSpeed
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.BasePreference
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.PreferenceCategory
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.PreferenceScreenPreference.Sorting
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook
import io.github.chbuffer.rencedxposed.youtube.misc.settings.PreferenceScreen

/**
 * Speed menu settings.  Used to organize all speed related settings together.
 */
internal val settingsMenuVideoSpeedGroup = mutableSetOf<BasePreference>()

@Suppress("unused")
fun YoutubeHook.PlaybackSpeed() {
    dependsOn(
        ::CustomPlaybackSpeed,
        ::RememberPlaybackSpeed,
        ::PlaybackSpeedButton,
    )

    PreferenceScreen.VIDEO.addPreferences(
        PreferenceCategory(
            key = "revanced_zz_video_key", // Dummy key to force the speed settings last.
            titleKey = null,
            sorting = Sorting.UNSORTED,
            tag = app.revanced.extension.shared.settings.preference.NoTitlePreferenceCategory::class.java,
            preferences = settingsMenuVideoSpeedGroup
        )
    )
}

