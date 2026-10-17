/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprnoda
 *  com.spire.presentation.packages.sprsyo
 */
package com.spire.presentation.drawing.transition;

import com.spire.presentation.packages.sprnoda;
import com.spire.presentation.packages.sprsyo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TransitionSpeed
extends recovery.build.EnumBase<TransitionSpeed> {
    public static final /* enum */ TransitionSpeed MEDIUM;
    private String spr_u203C_;
    private static final /* synthetic */ TransitionSpeed[] spr_u201D_;
    private int spr_u2031_;
    public static final /* enum */ TransitionSpeed NONE;
    public static final /* enum */ TransitionSpeed FAST;
    public static final /* enum */ TransitionSpeed SLOW;

    public String getName() {
        return this.spr_u203C_;
    }

    public static TransitionSpeed[] values() {
        return (TransitionSpeed[])spr_u201D_.clone();
    }

    public static TransitionSpeed valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TransitionSpeed.class, name);
    }

    static {
        FAST = new TransitionSpeed(sprsyo.spr_u2156__u201C_("k\u0006~\u0013"), 0, sprnoda.spr_u2156__u201C_("T,a9"), 0);
        MEDIUM = new TransitionSpeed(sprsyo.spr_u2156__u201C_("`\u0002i\u000ex\n"), 1, sprnoda.spr_u2156__u201C_("_(v$g "), 1);
        SLOW = new TransitionSpeed(sprsyo.spr_u2156__u201C_("~\u000bb\u0010"), 2, sprnoda.spr_u2156__u201C_("A!}:"), 2);
        NONE = new TransitionSpeed(sprsyo.spr_u2156__u201C_("c\bc\u0002"), 3, sprnoda.spr_u2156__u201C_("\\\"|("), 3);
        TransitionSpeed[] transitionSpeedArray = new TransitionSpeed[4];
        transitionSpeedArray[0] = FAST;
        transitionSpeedArray[1] = MEDIUM;
        transitionSpeedArray[2] = SLOW;
        transitionSpeedArray[3] = NONE;
        spr_u201D_ = transitionSpeedArray;
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    private TransitionSpeed(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }
}

