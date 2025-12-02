package io.github.chbuffer.rencedxposed.youtube.video.quality

import app.revanced.extension.youtube.videoplayer.VideoQualityDialogButton
import io.github.chbuffer.rencedxposed.R
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.SwitchPreference
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.ControlInitializer
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.PlayerControls
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.addBottomControl
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.initializeBottomControl
import io.github.chbuffer.rencedxposed.youtube.misc.settings.PreferenceScreen

fun YoutubeHook.VideoQualityDialogButton() {
    dependsOn(
        ::RememberVideoQuality,
        ::PlayerControls,
    )

    PreferenceScreen.PLAYER.addPreferences(
        SwitchPreference("revanced_video_quality_dialog_button"),
    )

    addBottomControl(R.layout.revanced_video_quality_dialog_button_container)
    initializeBottomControl(
        ControlInitializer(
            R.id.revanced_video_quality_dialog_button_container,
            VideoQualityDialogButton::initializeButton,
            VideoQualityDialogButton::setVisibility,
            VideoQualityDialogButton::setVisibilityImmediate,
            VideoQualityDialogButton::setVisibilityNegatedImmediate
        )
    )
}
