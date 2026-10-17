/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprtbq
 *  com.spire.presentation.packages.sprzuy
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprtbq;
import com.spire.presentation.packages.sprzuy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AnimationCalculationMode
extends recovery.build.EnumBase<AnimationCalculationMode> {
    private static final /* synthetic */ AnimationCalculationMode[] spr_u203C_;
    public static final /* enum */ AnimationCalculationMode FORMULA;
    public static final /* enum */ AnimationCalculationMode NONE;
    private int spr_u201D_;
    public static final /* enum */ AnimationCalculationMode DISCRETE;
    public static final /* enum */ AnimationCalculationMode LINEAR;
    private String spr_u2031_;

    public int getValue() {
        return this.spr_u201D_;
    }

    private AnimationCalculationMode(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static AnimationCalculationMode[] values() {
        return (AnimationCalculationMode[])spr_u203C_.clone();
    }

    public static AnimationCalculationMode valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AnimationCalculationMode.class, name);
    }

    public static AnimationCalculationMode getAnimationCalculationModeFromValue(long value) {
        int a;
        AnimationCalculationMode[] a2 = AnimationCalculationMode.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprzuy.spr_u2156__u201C_("*\u001bD\u001c\u0005\u0002\u0001T\u0010\u001c\r\u0007D\u0007\u001d\u0019\u0006\u001b\b\u001b\u0003\r0\r\u0014\u0011"));
    }

    public String getName() {
        return this.spr_u2031_;
    }

    static {
        NONE = new AnimationCalculationMode(sprtbq.spr_u2156__u201C_("\tP\tZ"), 0, sprzuy.spr_u2156__u201C_("*\u001b\n\u0011"), -1);
        DISCRETE = new AnimationCalculationMode(sprtbq.spr_u2156__u201C_("\u0003V\u0014\\\u0015Z\u0013Z"), 1, sprzuy.spr_u2156__u201C_(" \u001d\u0017\u0017\u0016\u0011\u0010\u0011"), 0);
        LINEAR = new AnimationCalculationMode(sprtbq.spr_u2156__u201C_("\u000bV\tZ\u0006M"), 2, sprzuy.spr_u2156__u201C_("(\u001d\n\u0011\u0005\u0006"), 1);
        FORMULA = new AnimationCalculationMode(sprtbq.spr_u2156__u201C_("Y\bM\nJ\u000b^"), 3, sprzuy.spr_u2156__u201C_("2\u000b\u0006\t\u0001\b\u0015"), 2);
        AnimationCalculationMode[] animationCalculationModeArray = new AnimationCalculationMode[4];
        animationCalculationModeArray[0] = NONE;
        animationCalculationModeArray[1] = DISCRETE;
        animationCalculationModeArray[2] = LINEAR;
        animationCalculationModeArray[3] = FORMULA;
        spr_u203C_ = animationCalculationModeArray;
    }
}

