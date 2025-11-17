package io.github.chbuffer.rencedxposed.youtube.interaction.downloads

import io.github.chbuffer.rencedxposed.AccessFlags
import io.github.chbuffer.rencedxposed.fingerprint

val offlineVideoEndpointFingerprint = fingerprint {
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returns("V")
    parameters(
        "Ljava/util/Map;",
        "L",
        "Ljava/lang/String", // VideoId
        "L",
    )
    strings("Object is not an offlineable video: ")
}