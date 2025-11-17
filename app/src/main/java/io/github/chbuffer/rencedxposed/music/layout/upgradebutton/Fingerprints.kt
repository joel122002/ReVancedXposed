package io.github.chbuffer.rencedxposed.music.layout.upgradebutton

import io.github.chbuffer.rencedxposed.AccessFlags
import io.github.chbuffer.rencedxposed.Opcode
import io.github.chbuffer.rencedxposed.findFieldDirect
import io.github.chbuffer.rencedxposed.fingerprint

internal val pivotBarConstructorFingerprint = fingerprint {
    accessFlags(AccessFlags.PUBLIC, AccessFlags.CONSTRUCTOR)
    returns("V")
    parameters("L", "Z")
    opcodes(
        Opcode.CHECK_CAST,
        Opcode.INVOKE_INTERFACE,
        Opcode.GOTO,
        Opcode.IPUT_OBJECT,
        Opcode.RETURN_VOID
    )
}

val pivotBarElementField = findFieldDirect {
    pivotBarConstructorFingerprint().declaredClass!!.fields.single { f -> f.typeName == "java.util.List" }
}