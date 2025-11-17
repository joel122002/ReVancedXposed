package io.github.chbuffer.rencedxposed.youtube.ad.video

import de.robv.android.xposed.XC_MethodReplacement
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook

fun YoutubeHook.VideoAds() {
    ::loadVideoAdsFingerprint.hookMethod(XC_MethodReplacement.DO_NOTHING)
}