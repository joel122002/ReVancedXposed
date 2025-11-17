package io.github.chbuffer.rencedxposed.spotify.misc.widgets

import io.github.chbuffer.rencedxposed.Opcode
import io.github.chbuffer.rencedxposed.fingerprint

val canBindAppWidgetPermissionFingerprint = fingerprint {
    strings("android.permission.BIND_APPWIDGET")
    opcodes(Opcode.AND_INT_LIT8)
}