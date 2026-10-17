/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcmfa
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprzhn
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprcmfa;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprzhn;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AnimationMotionPathEditMode
extends recovery.build.EnumBase<AnimationMotionPathEditMode> {
    public static final /* enum */ AnimationMotionPathEditMode Fixed;
    private int spr_u203C_;
    public static final /* enum */ AnimationMotionPathEditMode NONE;
    private String spr_u201D_;
    private static final /* synthetic */ AnimationMotionPathEditMode[] spr_u2031_;
    public static final /* enum */ AnimationMotionPathEditMode RELATIVE;

    private AnimationMotionPathEditMode(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public static AnimationMotionPathEditMode[] values() {
        return (AnimationMotionPathEditMode[])spr_u2031_.clone();
    }

    static {
        NONE = new AnimationMotionPathEditMode(sprzhn.spr_u2156__u201C_("<\n<\u0000"), 0, sprcmfa.spr_u2156__u201C_("H\u001ah\u0010"), -1);
        RELATIVE = new AnimationMotionPathEditMode(sprzhn.spr_u2156__u201C_(" \u0000>\u0004&\f$\u0000"), 1, sprcmfa.spr_u2156__u201C_("T\u0010j\u0014r\u001cp\u0010"), 0);
        Fixed = new AnimationMotionPathEditMode(sprzhn.spr_u2156__u201C_("\u0003\u001b=\u0017!"), 2, sprcmfa.spr_u2156__u201C_("3o\rc\u0011"), 1);
        AnimationMotionPathEditMode[] animationMotionPathEditModeArray = new AnimationMotionPathEditMode[3];
        animationMotionPathEditModeArray[0] = NONE;
        animationMotionPathEditModeArray[1] = RELATIVE;
        animationMotionPathEditModeArray[2] = Fixed;
        spr_u2031_ = animationMotionPathEditModeArray;
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public static AnimationMotionPathEditMode getAnimationMotionPathEditModeFromValue(long value) {
        int a;
        AnimationMotionPathEditMode[] a2 = AnimationMotionPathEditMode.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprzhn.spr_u2156__u201C_("<*R-\u00133\u0017e\u0006-\u001b6R6\u000b(\u0010*\u001e*\u0015<&<\u0002 "));
    }

    public static AnimationMotionPathEditMode valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AnimationMotionPathEditMode.class, name);
    }
}

