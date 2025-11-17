package io.github.chbuffer.rencedxposed.meta.ads

import io.github.chbuffer.rencedxposed.findMethodDirect
import io.github.chbuffer.rencedxposed.strings

val adInjectorFingerprint = findMethodDirect {
    findMethod {
        matcher {
            returnType = "void"
            strings(
                "SponsoredContentController.processValidatedContent",
            )
        }
    }.single()
}