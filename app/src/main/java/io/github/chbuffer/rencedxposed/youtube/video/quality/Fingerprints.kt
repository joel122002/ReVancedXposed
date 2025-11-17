package io.github.chbuffer.rencedxposed.youtube.video.quality

import io.github.chbuffer.rencedxposed.AccessFlags
import io.github.chbuffer.rencedxposed.Opcode
import io.github.chbuffer.rencedxposed.accessFlags
import io.github.chbuffer.rencedxposed.findMethodListDirect
import io.github.chbuffer.rencedxposed.fingerprint
import io.github.chbuffer.rencedxposed.literal
import io.github.chbuffer.rencedxposed.opcodes
import io.github.chbuffer.rencedxposed.parameters
import io.github.chbuffer.rencedxposed.resourceMappings
import io.github.chbuffer.rencedxposed.returns

val videoQualityItemOnClickParentFingerprint = fingerprint {
    returns("V")
    strings("VIDEO_QUALITIES_MENU_BOTTOM_SHEET_FRAGMENT")
}

/**
 * Resolves to class found in [videoQualityItemOnClickFingerprint].
 */
val videoQualityItemOnClickFingerprint = fingerprint {
    classMatcher { className(videoQualityItemOnClickParentFingerprint(dexkit).className) }
    methodMatcher { name = "onItemClick" }
}

val videoQualityQuickMenuAdvancedMenuDescription get() = resourceMappings[
    "string",
    "video_quality_quick_menu_advanced_menu_description",
]

val videoQualityMenuOptionsFingerprint = fingerprint {
    accessFlags(AccessFlags.STATIC)
    returns("[L")
    parameters("Landroid/content/Context", "L", "L")
    opcodes(
        Opcode.CONST_4, // First instruction of method.
        Opcode.CONST_4,
        Opcode.IF_EQZ,
        Opcode.IGET_BOOLEAN, // Use the quality menu, that contains the advanced menu.
        Opcode.IF_NEZ,
    )
    literal { videoQualityQuickMenuAdvancedMenuDescription }
}
val videoQualityBottomSheetListFragmentTitle get() = resourceMappings[
    "layout",
    "video_quality_bottom_sheet_list_fragment_title",
]

val videoQualityMenuViewInflateFingerprint = findMethodListDirect {
    // two matches in versions 20.43.32
    // one match in versions <=v20.42.xx
    findMethod {
        matcher {
            accessFlags(AccessFlags.PUBLIC, AccessFlags.FINAL)
            returns("L")
            parameters("L", "L", "L")
            opcodes(
                Opcode.INVOKE_SUPER,
                Opcode.CONST,
                Opcode.CONST_4,
                Opcode.INVOKE_VIRTUAL,
                Opcode.MOVE_RESULT_OBJECT,
                Opcode.CONST,
                Opcode.INVOKE_VIRTUAL,
                Opcode.MOVE_RESULT_OBJECT,
                Opcode.CONST_16,
                Opcode.INVOKE_VIRTUAL,
                Opcode.CONST,
                Opcode.INVOKE_VIRTUAL,
                Opcode.MOVE_RESULT_OBJECT,
                Opcode.CHECK_CAST,
            )
            literal { videoQualityBottomSheetListFragmentTitle }
        }
    }
}