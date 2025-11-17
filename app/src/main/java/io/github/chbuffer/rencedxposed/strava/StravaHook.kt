package io.github.chbuffer.rencedxposed.strava

import android.app.Application
import de.robv.android.xposed.callbacks.XC_LoadPackage
import io.github.chbuffer.rencedxposed.BaseHook
import io.github.chbuffer.rencedxposed.strava.subscription.UnlockSubscription
import io.github.chbuffer.rencedxposed.strava.upselling.DisableSubscriptionSuggestions

class StravaHook(app: Application, lpparam: XC_LoadPackage.LoadPackageParam) :
    BaseHook(app, lpparam) {
    override val hooks = arrayOf(
        ::UnlockSubscription,
        ::DisableSubscriptionSuggestions
    )
}

