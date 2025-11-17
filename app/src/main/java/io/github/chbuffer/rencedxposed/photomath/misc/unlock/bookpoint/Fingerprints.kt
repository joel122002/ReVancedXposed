package io.github.chbuffer.rencedxposed.photomath.misc.unlock.bookpoint

import io.github.chbuffer.rencedxposed.AccessFlags
import io.github.chbuffer.rencedxposed.fingerprint

val isBookpointEnabledFingerprint = fingerprint {
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returns("Z")
    parameters()
    strings(
        "NoGeoData",
        "NoCountryInGeo",
        "RemoteConfig",
        "GeoRCMismatch"
    )
}