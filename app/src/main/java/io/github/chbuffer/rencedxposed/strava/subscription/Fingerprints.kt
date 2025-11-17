package io.github.chbuffer.rencedxposed.strava.subscription

import io.github.chbuffer.rencedxposed.Opcode
import io.github.chbuffer.rencedxposed.fingerprint
import org.luckypray.dexkit.query.enums.StringMatchType

val getSubscribedFingerprint = fingerprint {
    opcodes(Opcode.IGET_BOOLEAN)
    classMatcher { className(".SubscriptionDetailResponse", StringMatchType.EndsWith) }
    methodMatcher { name = "getSubscribed" }
}