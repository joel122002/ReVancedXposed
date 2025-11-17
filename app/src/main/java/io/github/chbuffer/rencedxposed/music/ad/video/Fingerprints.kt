package io.github.chbuffer.rencedxposed.music.ad.video

import io.github.chbuffer.rencedxposed.Opcode
import io.github.chbuffer.rencedxposed.findMethodDirect
import io.github.chbuffer.rencedxposed.fingerprint

val showVideoAdsParentFingerprint = fingerprint {
    opcodes(
        Opcode.MOVE_RESULT_OBJECT,
        Opcode.INVOKE_VIRTUAL,
        Opcode.IGET_OBJECT,
    )
    strings("maybeRegenerateCpnAndStatsClient called unexpectedly, but no error.")
}

val showVideoAds = findMethodDirect {
    showVideoAdsParentFingerprint().invokes.findMethod {
        matcher {
            paramTypes("boolean")
        }
    }.single()
}