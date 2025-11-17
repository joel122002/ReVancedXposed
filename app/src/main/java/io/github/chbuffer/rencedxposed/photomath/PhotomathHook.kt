package io.github.chbuffer.rencedxposed.photomath

import android.app.Application
import de.robv.android.xposed.callbacks.XC_LoadPackage
import io.github.chbuffer.rencedxposed.BaseHook
import io.github.chbuffer.rencedxposed.photomath.misc.unlock.plus.UnlockPlus

class PhotomathHook(app: Application, lpparam: XC_LoadPackage.LoadPackageParam) : BaseHook(
    app, lpparam
) {
    override val hooks = arrayOf(::UnlockPlus)
}