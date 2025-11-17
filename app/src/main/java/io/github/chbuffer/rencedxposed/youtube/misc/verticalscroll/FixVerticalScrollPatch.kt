package io.github.chbuffer.rencedxposed.youtube.misc.verticalscroll

import de.robv.android.xposed.XC_MethodReplacement.returnConstant
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook

fun YoutubeHook.FixVerticalScroll() {
    ::canScrollVerticallyFingerprint.hookMethod(returnConstant(false))
}