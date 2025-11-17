package io.github.chbuffer.rencedxposed.strava.subscription

import io.github.chbuffer.rencedxposed.strava.StravaHook

fun StravaHook.UnlockSubscription() {
    ::getSubscribedFingerprint.hookMethod {
        before { param ->
            param.result = true
        }
    }
}