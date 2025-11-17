package io.github.chbuffer.rencedxposed.music.misc.backgroundplayback

import de.robv.android.xposed.XC_MethodReplacement
import io.github.chbuffer.rencedxposed.music.MusicHook

fun MusicHook.BackgroundPlayback() {
    ::backgroundPlaybackDisableFingerprint.hookMethod(XC_MethodReplacement.returnConstant(true))
    ::kidsBackgroundPlaybackPolicyControllerFingerprint.hookMethod(XC_MethodReplacement.DO_NOTHING)
}