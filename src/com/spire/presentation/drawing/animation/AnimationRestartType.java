/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprhnn
 *  com.spire.presentation.packages.sprmkaa
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprhnn;
import com.spire.presentation.packages.sprmkaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AnimationRestartType
extends recovery.build.EnumBase<AnimationRestartType> {
    public static final /* enum */ AnimationRestartType WHEN_OFF;
    private static final /* synthetic */ AnimationRestartType[] spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ AnimationRestartType ALWAYS;
    public static final /* enum */ AnimationRestartType NONE;
    private int spr_u2031_;
    public static final /* enum */ AnimationRestartType NEVER;

    public String getName() {
        return this.spr_u201D_;
    }

    public static AnimationRestartType getAnimationRestartTypeFromValue(long value) {
        int a;
        AnimationRestartType[] a2 = AnimationRestartType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprmkaa.spr_u2156__u201C_("T?:8{&\u007fpn8s#:#n\"s>}\u0011v9}>w5t$"));
    }

    public static AnimationRestartType[] values() {
        return (AnimationRestartType[])spr_u203C_.clone();
    }

    static {
        NONE = new AnimationRestartType(sprhnn.spr_u2156__u201C_("-S-Y"), 0, sprmkaa.spr_u2156__u201C_("T?t5"), -1);
        ALWAYS = new AnimationRestartType(sprhnn.spr_u2156__u201C_("\"P4]:O"), 1, sprmkaa.spr_u2156__u201C_("[<m1c#"), 0);
        WHEN_OFF = new AnimationRestartType(sprhnn.spr_u2156__u201C_("4T&R<S%Z"), 2, sprmkaa.spr_u2156__u201C_("M8\u007f>E\u001f|6"), 1);
        NEVER = new AnimationRestartType(sprhnn.spr_u2156__u201C_("R&J&N"), 3, sprmkaa.spr_u2156__u201C_("\u001e\u007f&\u007f\""), 2);
        AnimationRestartType[] animationRestartTypeArray = new AnimationRestartType[4];
        animationRestartTypeArray[0] = NONE;
        animationRestartTypeArray[1] = ALWAYS;
        animationRestartTypeArray[2] = WHEN_OFF;
        animationRestartTypeArray[3] = NEVER;
        spr_u203C_ = animationRestartTypeArray;
    }

    public static AnimationRestartType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AnimationRestartType.class, name);
    }

    private AnimationRestartType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    public int getValue() {
        return this.spr_u2031_;
    }
}

