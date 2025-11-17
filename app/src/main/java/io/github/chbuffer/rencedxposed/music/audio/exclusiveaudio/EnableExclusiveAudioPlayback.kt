package io.github.chbuffer.rencedxposed.music.audio.exclusiveaudio

import de.robv.android.xposed.XC_MethodReplacement
import io.github.chbuffer.rencedxposed.music.MusicHook

fun MusicHook.EnableExclusiveAudioPlayback() {
    ::AllowExclusiveAudioPlaybackFingerprint.hookMethod(XC_MethodReplacement.returnConstant(true))
}