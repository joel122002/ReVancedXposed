package io.github.chbuffer.rencedxposed.spotify

import android.app.Application
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam
import io.github.chbuffer.rencedxposed.BaseHook
import io.github.chbuffer.rencedxposed.injectHostClassLoaderToSelf
import io.github.chbuffer.rencedxposed.spotify.layout.hide.createbutton.HideCreateButton
import io.github.chbuffer.rencedxposed.spotify.misc.UnlockPremium
import io.github.chbuffer.rencedxposed.spotify.misc.privacy.SanitizeSharingLinks
import io.github.chbuffer.rencedxposed.spotify.misc.widgets.FixThirdPartyLaunchersWidgets

@Suppress("UNCHECKED_CAST")
class SpotifyHook(app: Application, lpparam: LoadPackageParam) : BaseHook(app, lpparam) {
    override val hooks = arrayOf(
        ::Extension,
        ::SanitizeSharingLinks,
        ::UnlockPremium,
        ::HideCreateButton,
        ::FixThirdPartyLaunchersWidgets
    )

    fun Extension() {
        // load stubbed spotify classes
        injectHostClassLoaderToSelf(this::class.java.classLoader!!, classLoader)
    }
}

