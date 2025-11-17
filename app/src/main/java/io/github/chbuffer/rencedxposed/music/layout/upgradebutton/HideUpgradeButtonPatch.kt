package io.github.chbuffer.rencedxposed.music.layout.upgradebutton

import de.robv.android.xposed.XposedHelpers
import io.github.chbuffer.rencedxposed.music.MusicHook

fun MusicHook.HideUpgradeButton() {
    ::pivotBarConstructorFingerprint.hookMethod {
        val pivotBarElementField = ::pivotBarElementField.field

        after { param ->
            val list = pivotBarElementField.get(param.thisObject)
            try {
                XposedHelpers.callMethod(list, "remove", 4)
            } catch (e: XposedHelpers.InvocationTargetError) {
                if (e.cause !is IndexOutOfBoundsException) throw e
            }
        }
    }
}