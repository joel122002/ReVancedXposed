package io.github.chbuffer.rencedxposed.youtube.layout.startupshortsreset

import io.github.chbuffer.rencedxposed.AccessFlags
import io.github.chbuffer.rencedxposed.findMethodDirect
import io.github.chbuffer.rencedxposed.fingerprint

val userWasInShortsFingerprint = fingerprint {
    returns("V")
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    parameters("Ljava/lang/Object;")
    strings("userIsInShorts: ")
}

val userWasInShortsBuilderFingerprint = findMethodDirect {
    val paramTypes = listOf("boolean", "int")
    userWasInShortsFingerprint().invokes.single {
        it.paramTypeNames.takeLast(2) == paramTypes
    }
}

/**
 * 18.15.40+
 */
val userWasInShortsConfigFingerprint = fingerprint {
    accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
    returns("Z")
    literal {
        45358360L
    }
}
