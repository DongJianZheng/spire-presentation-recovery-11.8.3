/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprvzaa
 *  com.spire.presentation.packages.sprweaa
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprvzaa;
import com.spire.presentation.packages.sprweaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AnimationTriggerType
extends recovery.build.EnumBase<AnimationTriggerType> {
    public static final /* enum */ AnimationTriggerType WITH_PREVIOUS;
    private String spr_u203C_;
    public static final /* enum */ AnimationTriggerType MIXED;
    private static final /* synthetic */ AnimationTriggerType[] spr_u201D_;
    public static final /* enum */ AnimationTriggerType ON_PAGE_CLICK;
    public static final /* enum */ AnimationTriggerType NONE;
    public static final /* enum */ AnimationTriggerType AFTER_PREVIOUS;
    private int spr_u2031_;

    static {
        AFTER_PREVIOUS = new AnimationTriggerType(sprweaa.spr_u2156__u201C_("DpQsWiUd@`LyPe"), 0, sprvzaa.spr_u2156__u201C_("[sNpHjJg_cSzOf"), 0);
        MIXED = new AnimationTriggerType(sprweaa.spr_u2156__u201C_("{Ln@r"), 1, sprvzaa.spr_u2156__u201C_("xSm_q"), 1);
        ON_PAGE_CLICK = new AnimationTriggerType(sprweaa.spr_u2156__u201C_("yKiUwBsZuI\u007fF}"), 2, sprvzaa.spr_u2156__u201C_("zTjJt]pEvV|Y~"), 2);
        WITH_PREVIOUS = new AnimationTriggerType(sprweaa.spr_u2156__u201C_("aLbMiUd@`LyPe"), 3, sprvzaa.spr_u2156__u201C_("bSaRjJg_cSzOf"), 3);
        NONE = new AnimationTriggerType(sprweaa.spr_u2156__u201C_("KyKs"), 4, sprvzaa.spr_u2156__u201C_("TzTp"), 4);
        AnimationTriggerType[] animationTriggerTypeArray = new AnimationTriggerType[5];
        animationTriggerTypeArray[0] = AFTER_PREVIOUS;
        animationTriggerTypeArray[1] = MIXED;
        animationTriggerTypeArray[2] = ON_PAGE_CLICK;
        animationTriggerTypeArray[3] = WITH_PREVIOUS;
        animationTriggerTypeArray[4] = NONE;
        spr_u201D_ = animationTriggerTypeArray;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    private AnimationTriggerType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }

    public static AnimationTriggerType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AnimationTriggerType.class, name);
    }

    public static AnimationTriggerType[] values() {
        return (AnimationTriggerType[])spr_u201D_.clone();
    }
}

