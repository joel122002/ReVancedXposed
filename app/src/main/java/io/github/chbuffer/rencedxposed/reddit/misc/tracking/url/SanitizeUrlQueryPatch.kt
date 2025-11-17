package io.github.chbuffer.rencedxposed.reddit.misc.tracking.url

import io.github.chbuffer.rencedxposed.reddit.RedditHook

fun RedditHook.SanitizeUrlQuery() {
    ::shareLinkFormatterFingerprint.hookMethod {
        before {
            it.result = it.args[0]
        }
    }
}