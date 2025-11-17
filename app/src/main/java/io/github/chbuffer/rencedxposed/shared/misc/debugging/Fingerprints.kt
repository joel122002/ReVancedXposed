package io.github.chbuffer.rencedxposed.shared.misc.debugging

import io.github.chbuffer.rencedxposed.AccessFlags
import io.github.chbuffer.rencedxposed.TargetApp
import io.github.chbuffer.rencedxposed.accessFlags
import io.github.chbuffer.rencedxposed.findClassDirect
import io.github.chbuffer.rencedxposed.fingerprint
import io.github.chbuffer.rencedxposed.parameters
import io.github.chbuffer.rencedxposed.returns
import io.github.chbuffer.rencedxposed.strings

internal val experimentalFeatureFlagParentFingerprint = findClassDirect {
    findMethod {
        matcher {
            accessFlags(AccessFlags.STATIC)
            returns("L")
            parameters("L", "J", "[B")
            strings("Unable to parse proto typed experiment flag: ")
        }
    }.map { it.declaredClass }.distinct().single()!!
}

internal val experimentalBooleanFeatureFlagFingerprint = fingerprint {
    classMatcher { className(experimentalFeatureFlagParentFingerprint(dexkit).name) }
    accessFlags(AccessFlags.STATIC)
    returns("Z")
    parameters("L", "J", "Z")
}

internal val experimentalDoubleFeatureFlagFingerprint = fingerprint {
    classMatcher { className(experimentalFeatureFlagParentFingerprint(dexkit).name) }
    accessFlags(AccessFlags.STATIC)
    returns("D")
    parameters("L", "J", "D")
}

internal val experimentalLongFeatureFlagFingerprint = fingerprint {
    classMatcher { className(experimentalFeatureFlagParentFingerprint(dexkit).name) }
    accessFlags(AccessFlags.STATIC)
    returns("J")
    parameters("L", "J", "J")
}

@get:TargetApp("youtube")
internal val experimentalStringFeatureFlagFingerprint = fingerprint {
    classMatcher { className(experimentalFeatureFlagParentFingerprint(dexkit).name) }
    accessFlags(AccessFlags.STATIC)
    returns("Ljava/lang/String;")
    parameters("L", "J", "Ljava/lang/String;")
}
