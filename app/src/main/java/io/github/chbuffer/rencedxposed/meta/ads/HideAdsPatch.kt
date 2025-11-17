package io.github.chbuffer.rencedxposed.meta.ads

import de.robv.android.xposed.XC_MethodReplacement
import io.github.chbuffer.rencedxposed.meta.MetaHook

fun MetaHook.HideAds() {
    ::adInjectorFingerprint.hookMethod(XC_MethodReplacement.DO_NOTHING)
}