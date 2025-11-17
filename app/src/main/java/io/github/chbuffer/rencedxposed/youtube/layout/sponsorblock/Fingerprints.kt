package io.github.chbuffer.rencedxposed.youtube.layout.sponsorblock

import io.github.chbuffer.rencedxposed.AccessFlags
import io.github.chbuffer.rencedxposed.accessFlags
import io.github.chbuffer.rencedxposed.findFieldDirect
import io.github.chbuffer.rencedxposed.findMethodDirect
import io.github.chbuffer.rencedxposed.fingerprint
import io.github.chbuffer.rencedxposed.parameters
import io.github.chbuffer.rencedxposed.resourceMappings
import io.github.chbuffer.rencedxposed.returns
import io.github.chbuffer.rencedxposed.youtube.shared.seekbarFingerprint

val SponsorBarRect = findFieldDirect {
    val clazz = seekbarFingerprint().declaredClass!!
    clazz.findMethod {
        matcher {
            addInvoke {
                name = "invalidate"
                paramTypes("android.graphics.Rect")
            }
        }
    }.single().usingFields.last { it.field.typeName == "android.graphics.Rect" }.field
}

val seekbarOnDrawFingerprint = findMethodDirect {
    seekbarFingerprint().declaredClass!!.findMethod {
        matcher {
            name = "onDraw"
        }
    }.single()
}

val inset_overlay_view_layout get() = resourceMappings["id", "inset_overlay_view_layout"]

val controlsOverlayFingerprint = findMethodDirect {
    findMethod {
        matcher {
            addUsingNumber(inset_overlay_view_layout)
            paramCount = 0
            returnType = "void"
        }
    }.single()
}

val AdProgressTextVisibility = fingerprint {
    definingClass("Lcom/google/android/libraries/youtube/ads/player/ui/AdProgressTextView;")
    name("setVisibility")
}

internal val adProgressTextViewVisibilityFingerprint = findMethodDirect {
    AdProgressTextVisibility().callers.findMethod {
        matcher {
            accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
            returns("V")
            parameters("Z")
        }
    }.single()
}