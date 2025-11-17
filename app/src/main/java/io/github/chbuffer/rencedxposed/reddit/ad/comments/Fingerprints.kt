package io.github.chbuffer.rencedxposed.reddit.ad.comments

import io.github.chbuffer.rencedxposed.fingerprint

val hideCommentAdsFingerprint = fingerprint {
    strings(
        "link",
        // CommentPageRepository is not returning a link object
        "is not returning a link object"
    )
}