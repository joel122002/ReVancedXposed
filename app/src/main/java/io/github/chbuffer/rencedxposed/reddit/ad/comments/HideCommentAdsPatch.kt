package io.github.chbuffer.rencedxposed.reddit.ad.comments

import app.renced.extension.shared.Logger
import io.github.chbuffer.rencedxposed.reddit.RedditHook

fun RedditHook.HideCommentAds() {
    ::hideCommentAdsFingerprint.hookMethod {
        before {
            Logger.printDebug { "Hide Comment" }
            it.result = Object()
        }
    }
}