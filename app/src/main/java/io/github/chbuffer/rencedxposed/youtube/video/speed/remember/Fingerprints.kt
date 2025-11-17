package io.github.chbuffer.rencedxposed.youtube.video.speed.remember

import io.github.chbuffer.rencedxposed.findFieldDirect
import io.github.chbuffer.rencedxposed.fingerprint

internal val initializePlaybackSpeedValuesFingerprint = fingerprint {
    parameters("[L", "I")
    strings("menu_item_playback_speed")
}

val onItemClickListenerClassFieldReference = findFieldDirect {
    initializePlaybackSpeedValuesFingerprint().usingFields.first().field
}