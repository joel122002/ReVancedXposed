package io.github.chbuffer.rencedxposed.youtube.misc.verticalscroll

import io.github.chbuffer.rencedxposed.AccessFlags
import io.github.chbuffer.rencedxposed.Opcode
import io.github.chbuffer.rencedxposed.fingerprint
import org.luckypray.dexkit.query.enums.StringMatchType

val canScrollVerticallyFingerprint = fingerprint {
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returns("Z")
    parameters()
    opcodes(
        Opcode.MOVE_RESULT,
        Opcode.RETURN,
        Opcode.INVOKE_VIRTUAL,
        Opcode.MOVE_RESULT
    )
    classMatcher { className(".SwipeRefreshLayout", StringMatchType.EndsWith) }
}