package io.github.chbuffer.rencedxposed.meta

import android.app.Application
import de.robv.android.xposed.callbacks.XC_LoadPackage
import io.github.chbuffer.rencedxposed.BaseHook
import io.github.chbuffer.rencedxposed.meta.ads.HideAds

class MetaHook(app: Application, lpparam: XC_LoadPackage.LoadPackageParam) :
    BaseHook(app, lpparam) {
    override val hooks = arrayOf(::HideAds)
}