package io.github.chbuffer.rencedxposed.youtube.interaction.copyvideourl

import app.revanced.extension.youtube.videoplayer.CopyVideoUrlButton
import app.revanced.extension.youtube.videoplayer.CopyVideoUrlTimestampButton
import io.github.chbuffer.rencedxposed.R
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.SwitchPreference
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.ControlInitializer
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.PlayerControls
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.addBottomControl
import io.github.chbuffer.rencedxposed.youtube.misc.playercontrols.initializeBottomControl
import io.github.chbuffer.rencedxposed.youtube.misc.settings.PreferenceScreen
import io.github.chbuffer.rencedxposed.youtube.video.information.VideoInformation

fun YoutubeHook.CopyVideoUrl() {
    dependsOn(
        ::PlayerControls,
        ::VideoInformation,
    )

    PreferenceScreen.PLAYER.addPreferences(
        SwitchPreference("revanced_copy_video_url"),
        SwitchPreference("revanced_copy_video_url_timestamp"),
    )

    addBottomControl(R.layout.revanced_copy_video_url_button)
    initializeBottomControl(
        ControlInitializer(
            R.id.revanced_copy_video_url_timestamp_button,
            CopyVideoUrlTimestampButton::initializeButton,
            CopyVideoUrlTimestampButton::setVisibility,
            CopyVideoUrlTimestampButton::setVisibilityImmediate,
            CopyVideoUrlTimestampButton::setVisibilityNegatedImmediate
        )
    )
    initializeBottomControl(
        ControlInitializer(
            R.id.revanced_copy_video_url_button,
            CopyVideoUrlButton::initializeButton,
            CopyVideoUrlButton::setVisibility,
            CopyVideoUrlButton::setVisibilityImmediate,
            CopyVideoUrlButton::setVisibilityNegatedImmediate
        )
    )
}