package io.github.chbuffer.rencedxposed.photomath.misc.unlock.bookpoint

import de.robv.android.xposed.XC_MethodReplacement
import io.github.chbuffer.rencedxposed.photomath.PhotomathHook

fun PhotomathHook.EnableBookpoint() {
    ::isBookpointEnabledFingerprint.hookMethod(XC_MethodReplacement.returnConstant(true))
}