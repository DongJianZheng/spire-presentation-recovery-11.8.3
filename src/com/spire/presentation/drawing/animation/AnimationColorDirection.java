/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjas
 *  com.spire.presentation.packages.spryxg
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjas;
import com.spire.presentation.packages.spryxg;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AnimationColorDirection
extends recovery.build.EnumBase<AnimationColorDirection> {
    public static final /* enum */ AnimationColorDirection CLOCKWISE;
    private static final /* synthetic */ AnimationColorDirection[] spr_u203C_;
    private int spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ AnimationColorDirection Counter_Clockwise;
    public static final /* enum */ AnimationColorDirection NONE;

    private AnimationColorDirection(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static AnimationColorDirection valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AnimationColorDirection.class, name);
    }

    static {
        NONE = new AnimationColorDirection(spryxg.spr_u2156__u201C_("A\u0013A\u0019"), 0, sprjas.spr_u2156__u201C_("MJm@"), -1);
        CLOCKWISE = new AnimationColorDirection(spryxg.spr_u2156__u201C_("\u001fC\u0013L\u0017X\u0015\\\u0019"), 1, sprjas.spr_u2156__u201C_("foJ`NtLp@"), 0);
        Counter_Clockwise = new AnimationColorDirection(spryxg.spr_u2156__u201C_("\u001f`)a(j.P\u001fc3l7x5|9"), 2, sprjas.spr_u2156__u201C_("flPmQfW\\foJ`NtLp@"), 1);
        AnimationColorDirection[] animationColorDirectionArray = new AnimationColorDirection[3];
        animationColorDirectionArray[0] = NONE;
        animationColorDirectionArray[1] = CLOCKWISE;
        animationColorDirectionArray[2] = Counter_Clockwise;
        spr_u203C_ = animationColorDirectionArray;
    }

    public static AnimationColorDirection[] values() {
        return (AnimationColorDirection[])spr_u203C_.clone();
    }

    public static AnimationColorDirection getAnimationColorDirectionFromValue(long value) {
        int a;
        AnimationColorDirection[] a2 = AnimationColorDirection.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spryxg.spr_u2156__u201C_("A3/4n*j|{4f///v1m3c3h%[%\u007f9"));
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public int getValue() {
        return this.spr_u201D_;
    }
}

