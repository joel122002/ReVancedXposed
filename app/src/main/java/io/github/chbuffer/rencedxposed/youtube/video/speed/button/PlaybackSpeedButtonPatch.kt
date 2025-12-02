package io.github.chbuffer.rencedxposed.youtube.video.speed.button

import app.revanced.extension.youtube.videoplayer.PlaybackSpeedDialogButton
import io.github.chbuffer.rencedxposed.R
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.SwitchPreference
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.ControlInitializer
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.PlayerControls
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.addBottomControl
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.initializeBottomControl
import io.github.chbuffer.rencedxposed.youtube.misc.settings.PreferenceScreen
import io.github.chbuffer.rencedxposed.youtube.video.information.VideoInformation
import io.github.chbuffer.rencedxposed.youtube.video.information.userSelectedPlaybackSpeedHook
import io.github.chbuffer.rencedxposed.youtube.video.information.videoSpeedChangedHook
import io.github.chbuffer.rencedxposed.youtube.video.speed.custom.CustomPlaybackSpeed

fun YoutubeHook.PlaybackSpeedButton() {
    dependsOn(
        ::CustomPlaybackSpeed,
        ::PlayerControls,
        ::VideoInformation,
    )

    PreferenceScreen.PLAYER.addPreferences(
        SwitchPreference("revanced_playback_speed_dialog_button"),
    )

    addBottomControl(R.layout.revanced_playback_speed_dialog_button)
    initializeBottomControl(
        ControlInitializer(
            R.id.revanced_playback_speed_dialog_button_container,
            PlaybackSpeedDialogButton::initializeButton,
            PlaybackSpeedDialogButton::setVisibility,
            PlaybackSpeedDialogButton::setVisibilityImmediate,
            PlaybackSpeedDialogButton::setVisibilityNegatedImmediate,
        )
    )

    videoSpeedChangedHook.add { PlaybackSpeedDialogButton.videoSpeedChanged(it) }
    userSelectedPlaybackSpeedHook.add { PlaybackSpeedDialogButton.videoSpeedChanged(it) }
}

