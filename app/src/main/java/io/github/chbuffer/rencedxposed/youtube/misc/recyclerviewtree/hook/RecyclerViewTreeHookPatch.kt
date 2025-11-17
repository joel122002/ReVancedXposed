package io.github.chbuffer.rencedxposed.youtube.misc.recyclerviewtree.hook

import android.support.v7.widget.RecyclerView
import io.github.chbuffer.rencedxposed.scopedHook
import io.github.chbuffer.rencedxposed.youtube.YoutubeHook

val addRecyclerViewTreeHook = mutableListOf<(RecyclerView) -> Unit>()

fun YoutubeHook.recyclerViewTreeHook() {
    ::recyclerViewTreeObserverFingerprint.hookMethod(scopedHook(::RecyclerView_addOnScrollListener.member) {
        before {
            val recyclerView = it.thisObject as RecyclerView
            addRecyclerViewTreeHook.forEach { hook ->
                hook(recyclerView)
            }
        }
    })
}