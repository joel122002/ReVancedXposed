package io.github.chbuffer.rencedxposed.photomath.misc.unlock.plus

import de.robv.android.xposed.XC_MethodReplacement
import io.github.chbuffer.rencedxposed.photomath.PhotomathHook
import io.github.chbuffer.rencedxposed.photomath.misc.unlock.bookpoint.EnableBookpoint

fun PhotomathHook.UnlockPlus() {
    dependsOn(::EnableBookpoint)
    ::isPlusUnlockedFingerprint.hookMethod(XC_MethodReplacement.returnConstant(true))
}