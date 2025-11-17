package io.github.chbuffer.rencedxposed.music

import android.app.Application
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam
import io.github.chbuffer.rencedxposed.BaseHook
import io.github.chbuffer.rencedxposed.music.ad.video.HideVideoAds
import io.github.chbuffer.rencedxposed.music.audio.exclusiveaudio.EnableExclusiveAudioPlayback
import io.github.chbuffer.rencedxposed.music.layout.premium.HideGetPremium
import io.github.chbuffer.rencedxposed.music.layout.upgradebutton.HideUpgradeButton
import io.github.chbuffer.rencedxposed.music.misc.backgroundplayback.BackgroundPlayback
import io.github.chbuffer.rencedxposed.music.misc.debugging.EnableDebugging
import io.github.chbuffer.rencedxposed.music.misc.privacy.SanitizeSharingLinks
import io.github.chbuffer.rencedxposed.music.misc.settings.SettingsHook
import io.github.chbuffer.rencedxposed.shared.misc.CheckRecycleBitmapMediaSession

class MusicHook(app: Application, lpparam: LoadPackageParam) : BaseHook(app, lpparam) {
    override val hooks = arrayOf(
        ::ExtensionResourceHook,
        ::HideVideoAds,
        ::BackgroundPlayback,
        ::HideUpgradeButton,
        ::HideGetPremium,
        ::EnableExclusiveAudioPlayback,
        ::CheckRecycleBitmapMediaSession,
        ::EnableDebugging,
        ::SanitizeSharingLinks,
        ::SettingsHook
    )
}