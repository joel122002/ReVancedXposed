package io.github.chbuffer.rencedxposed.youtube.layout.startupshortsreset

import app.revanced.extension.youtube.patches.DisableResumingStartupShortsPlayerPatch
import io.github.chbuffer.rencedxposed.scopedHook
import io.github.chbuffer.rencedxposed.shared.misc.settings.preference.SwitchPreference
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook
import io.github.chbuffer.rencedxposed.youtube.misc.settings.PreferenceScreen

fun YoutubeHook.DisableResumingShortsOnStartup() {
    PreferenceScreen.SHORTS.addPreferences(
        SwitchPreference("revanced_disable_resuming_shorts_player"),
    )

    ::userWasInShortsFingerprint.hookMethod(scopedHook(::userWasInShortsBuilderFingerprint.member) {
        val arg = ::userWasInShortsBuilderFingerprint.dexMethod.paramTypeNames.indexOf("boolean")
        before {
            it.args[arg] =
                DisableResumingStartupShortsPlayerPatch.disableResumingStartupShortsPlayer(it.args[arg] as Boolean)
        }
    })

    ::userWasInShortsConfigFingerprint.hookMethod {
        before {
            if (DisableResumingStartupShortsPlayerPatch.disableResumingStartupShortsPlayer())
                it.result = false
        }
    }
}