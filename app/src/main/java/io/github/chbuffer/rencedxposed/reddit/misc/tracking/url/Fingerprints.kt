package io.github.chbuffer.rencedxposed.reddit.misc.tracking.url

import io.github.chbuffer.rencedxposed.findMethodDirect

val shareLinkFormatterFingerprint = findMethodDirect {
    findMethod {
        matcher {
            returnType = "java.lang.String"
            paramTypes("java.lang.String", null)
            usingEqStrings(
                "url",
                "getQueryParameterNames(...)",
                "getQueryParameters(...)",
                "toString(...)"
            )
        }
    }.single()
}