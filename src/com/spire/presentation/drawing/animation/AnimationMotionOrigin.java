/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprbqy
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprndo
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprbqy;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprndo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AnimationMotionOrigin
extends recovery.build.EnumBase<AnimationMotionOrigin> {
    public static final /* enum */ AnimationMotionOrigin LAYOUT;
    private String spr_u203C_;
    private int spr_u201D_;
    private static final /* synthetic */ AnimationMotionOrigin[] spr_u2031_;
    public static final /* enum */ AnimationMotionOrigin PARENT;
    public static final /* enum */ AnimationMotionOrigin NONE;

    static {
        NONE = new AnimationMotionOrigin(sprbqy.spr_u2156__u201C_("\u001d\t\u001d\u0003"), 0, sprndo.spr_u2156__u201C_("(N\bD"), -1);
        PARENT = new AnimationMotionOrigin(sprbqy.spr_u2156__u201C_("\u0003\u0007\u0001\u0003\u001d\u0012"), 1, sprndo.spr_u2156__u201C_("6@\u0014D\bU"), 0);
        LAYOUT = new AnimationMotionOrigin(sprbqy.spr_u2156__u201C_("\u001f\u0007\n\t\u0006\u0012"), 2, sprndo.spr_u2156__u201C_("*@\u001fN\u0013U"), 1);
        AnimationMotionOrigin[] animationMotionOriginArray = new AnimationMotionOrigin[3];
        animationMotionOriginArray[0] = NONE;
        animationMotionOriginArray[1] = PARENT;
        animationMotionOriginArray[2] = LAYOUT;
        spr_u2031_ = animationMotionOriginArray;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public static AnimationMotionOrigin[] values() {
        return (AnimationMotionOrigin[])spr_u2031_.clone();
    }

    public static AnimationMotionOrigin valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AnimationMotionOrigin.class, name);
    }

    private AnimationMotionOrigin(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static AnimationMotionOrigin getAnimationMotionOriginFromValue(long value) {
        int a;
        AnimationMotionOrigin[] a2 = AnimationMotionOrigin.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprbqy.spr_u2156__u201C_("\u001d)s.206f'.:5s5*+1)?)4?\u0007?##"));
    }
}

