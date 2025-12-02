package io.github.chbuffer.rencedxposed.youtube

import android.app.Activity
import android.app.Application
import app.revanced.extension.shared.Utils
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam
import io.github.chbuffer.rencedxposed.BaseHook
import io.github.chbuffer.rencedxposed.addModuleAssets
import io.github.chbuffer.rencedxposed.injectHostClassLoaderToSelf
import io.github.chbuffer.rencedxposed.shared.misc.CheckRecycleBitmapMediaSession
import io.github.chbuffer.rencedxposed.youtube.ad.general.HideAds
import io.github.chbuffer.rencedxposed.youtube.ad.video.VideoAds
import io.github.chbuffer.rencedxposed.youtube.interaction.copyvideourl.CopyVideoUrl
import io.github.chbuffer.rencedxposed.youtube.interaction.downloads.Downloads
import io.github.chbuffer.rencedxposed.youtube.interaction.swipecontrols.SwipeControls
import io.github.chbuffer.rencedxposed.youtube.layout.buttons.action.HideButtons
import io.github.chbuffer.rencedxposed.youtube.layout.buttons.navigation.NavigationButtons
import io.github.chbuffer.rencedxposed.youtube.layout.hide.general.HideLayoutComponents
import io.github.chbuffer.rencedxposed.youtube.layout.hide.shorts.HideShortsComponents
import io.github.chbuffer.rencedxposed.youtube.layout.sponsorblock.SponsorBlock
import io.github.chbuffer.rencedxposed.youtube.layout.startupshortsreset.DisableResumingShortsOnStartup
import io.github.chbuffer.rencedxposed.youtube.misc.backgroundplayback.BackgroundPlayback
import io.github.chbuffer.rencedxposed.youtube.misc.debugging.EnableDebugging
import io.github.chbuffer.rencedxposed.youtube.misc.privacy.SanitizeSharingLinks
import io.github.chbuffer.rencedxposed.youtube.misc.settings.SettingsHook
import io.github.chbuffer.rencedxposed.youtube.shared.YOUTUBE_MAIN_ACTIVITY_CLASS_TYPE
import io.github.chbuffer.rencedxposed.youtube.video.audio.ForceOriginalAudio
import io.github.chbuffer.rencedxposed.youtube.video.quality.VideoQuality
import io.github.chbuffer.rencedxposed.youtube.video.speed.PlaybackSpeed
import org.luckypray.dexkit.wrap.DexMethod

class YoutubeHook(
    app: Application,
    lpparam: LoadPackageParam
) : BaseHook(app, lpparam) {

    override val hooks = arrayOf(
        ::ExtensionHook,
        ::VideoAds,
        ::BackgroundPlayback,
        ::SanitizeSharingLinks,
        ::HideAds,
        ::SponsorBlock,
        ::CopyVideoUrl,
        ::Downloads,
        ::HideShortsComponents,
        ::NavigationButtons,
        ::SwipeControls,
        ::VideoQuality,
        ::DisableResumingShortsOnStartup,
        ::HideLayoutComponents,
        ::HideButtons,
        ::PlaybackSpeed,
        ::EnableDebugging,
        ::ForceOriginalAudio,
        ::CheckRecycleBitmapMediaSession,
        // make sure settingsHook at end to build preferences
        ::SettingsHook
    )

    fun ExtensionHook() {
        injectHostClassLoaderToSelf(this::class.java.classLoader!!, classLoader)
        DexMethod("$YOUTUBE_MAIN_ACTIVITY_CLASS_TYPE->onCreate(Landroid/os/Bundle;)V").hookMethod {
            before {
                val mainActivity = it.thisObject as Activity
                mainActivity.addModuleAssets()
                Utils.setContext(mainActivity)
            }
        }

        ExtensionResourceHook()
    }
}
