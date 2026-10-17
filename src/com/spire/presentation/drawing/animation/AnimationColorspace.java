/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprksb
 *  com.spire.presentation.packages.sprshha
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprksb;
import com.spire.presentation.packages.sprshha;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AnimationColorspace
extends recovery.build.EnumBase<AnimationColorspace> {
    private static final /* synthetic */ AnimationColorspace[] spr_u203C_;
    public static final /* enum */ AnimationColorspace RGB;
    public static final /* enum */ AnimationColorspace NONE;
    private String spr_u201D_;
    private int spr_u2031_;
    public static final /* enum */ AnimationColorspace HSL;

    public String getName() {
        return this.spr_u201D_;
    }

    public static AnimationColorspace[] values() {
        return (AnimationColorspace[])spr_u203C_.clone();
    }

    private AnimationColorspace(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    static {
        NONE = new AnimationColorspace(sprksb.spr_u2156__u201C_("2\u00172\u001d"), 0, sprshha.spr_u2156__u201C_("\u000bC+I"), -1);
        RGB = new AnimationColorspace(sprksb.spr_u2156__u201C_("\n;\u001a"), 1, sprshha.spr_u2156__u201C_("~\u0002n"), 0);
        HSL = new AnimationColorspace(sprksb.spr_u2156__u201C_("\u0010/\u0014"), 2, sprshha.spr_u2156__u201C_("d\u0016`"), 1);
        AnimationColorspace[] animationColorspaceArray = new AnimationColorspace[3];
        animationColorspaceArray[0] = NONE;
        animationColorspaceArray[1] = RGB;
        animationColorspaceArray[2] = HSL;
        spr_u203C_ = animationColorspaceArray;
    }

    public static AnimationColorspace valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AnimationColorspace.class, name);
    }

    public static AnimationColorspace getAnimationColorspaceFromValue(long value) {
        int a;
        AnimationColorspace[] a2 = AnimationColorspace.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprksb.spr_u2156__u201C_("27\\0\u001d.\u0019x\b0\u0015+\\+\u00055\u001e7\u00107\u001b!(!\f="));
    }

    public int getValue() {
        return this.spr_u2031_;
    }
}

