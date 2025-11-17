package io.github.chbuffer.rencedxposed.strava.upselling

import io.github.chbuffer.rencedxposed.Opcode
import io.github.chbuffer.rencedxposed.fingerprint
import org.luckypray.dexkit.query.enums.StringMatchType

val getModulesFingerprint = fingerprint {
    opcodes(Opcode.IGET_OBJECT)
    methodMatcher { name = "getModules" }
    classMatcher { className(".GenericLayoutEntry", StringMatchType.EndsWith) }
}
