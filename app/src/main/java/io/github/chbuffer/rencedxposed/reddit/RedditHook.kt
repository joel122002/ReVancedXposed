package io.github.chbuffer.rencedxposed.reddit

import android.app.Application
import de.robv.android.xposed.callbacks.XC_LoadPackage
import io.github.chbuffer.rencedxposed.BaseHook
import io.github.chbuffer.rencedxposed.reddit.ad.general.HideAds
import io.github.chbuffer.rencedxposed.reddit.misc.tracking.url.SanitizeUrlQuery

class RedditHook(app: Application, lpparam: XC_LoadPackage.LoadPackageParam) :
    BaseHook(app, lpparam) {
    override val hooks = arrayOf(
        ::HideAds,
        ::SanitizeUrlQuery,
    )
}