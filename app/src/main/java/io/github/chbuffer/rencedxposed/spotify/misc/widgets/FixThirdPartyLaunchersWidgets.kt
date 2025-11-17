package io.github.chbuffer.rencedxposed.spotify.misc.widgets

import de.robv.android.xposed.XC_MethodReplacement
import io.github.chbuffer.rencedxposed.spotify.SpotifyHook

fun SpotifyHook.FixThirdPartyLaunchersWidgets() {
    ::canBindAppWidgetPermissionFingerprint.hookMethod(XC_MethodReplacement.returnConstant(true))
}