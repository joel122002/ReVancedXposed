package io.github.chbuffer.rencedxposed.photomath.misc.unlock.plus

import io.github.chbuffer.rencedxposed.AccessFlags
import io.github.chbuffer.rencedxposed.fingerprint
import org.luckypray.dexkit.query.enums.StringMatchType

val isPlusUnlockedFingerprint = fingerprint {
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returns("Z")
    strings("genius")
    classMatcher { className(".User", StringMatchType.EndsWith) }
}