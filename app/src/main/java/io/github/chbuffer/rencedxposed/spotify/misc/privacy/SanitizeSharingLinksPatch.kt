package io.github.chbuffer.rencedxposed.spotify.misc.privacy

import android.content.ClipData
import app.revanced.extension.spotify.misc.privacy.SanitizeSharingLinksPatch
import de.robv.android.xposed.XposedHelpers
import io.github.chbuffer.rencedxposed.scopedHook
import io.github.chbuffer.rencedxposed.spotify.SpotifyHook

fun SpotifyHook.SanitizeSharingLinks() {
    ::shareCopyUrlFingerprint.hookMethod(
        scopedHook(
            XposedHelpers.findMethodExact(
                ClipData::class.java.name,
                lpparam.classLoader,
                "newPlainText",
                CharSequence::class.java,
                CharSequence::class.java
            )
        ) {
            before { param ->
                val url = param.args[1] as String
                param.args[1] = SanitizeSharingLinksPatch.sanitizeSharingLink(url)
            }
        })

    ::formatAndroidShareSheetUrlFingerprint.hookMethod {
        before { param ->
            val url = param.args[1] as String
            param.args[1] = SanitizeSharingLinksPatch.sanitizeSharingLink(url)
        }
    }
}