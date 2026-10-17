/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprnuba
 *  com.spire.presentation.packages.sprxkr
 */
package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprnuba;
import com.spire.presentation.packages.sprxkr;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class EffectFillType
extends recovery.build.EnumBase<EffectFillType> {
    private String spr_u203C_;
    private int spr_u201D_;
    public static final /* enum */ EffectFillType NONE = new EffectFillType(sprxkr.spr_u2156__u201C_("B\u0005B\u000f"), 0, sprnuba.spr_u2156__u201C_("\u000e\u0017.\u001d"), -1);
    public static final /* enum */ EffectFillType Transition;
    public static final /* enum */ EffectFillType FREEZE;
    private static final /* synthetic */ EffectFillType[] spr_u2031_;
    public static final /* enum */ EffectFillType HOLD;
    public static final /* enum */ EffectFillType REMOVE;

    public static EffectFillType[] values() {
        return (EffectFillType[])spr_u2031_.clone();
    }

    private EffectFillType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static EffectFillType getEffectFillTypeFromValue(long value) {
        int a;
        EffectFillType[] a2 = EffectFillType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprnuba.spr_u2156__u201C_("\u000e\u0017`\u0010!\u000e%X4\u0010)\u000b`\u000b4\n)\u0016'9,\u0011'\u0016-\u001d.\f"));
    }

    static {
        REMOVE = new EffectFillType("REMOVE", 1, sprxkr.spr_u2156__u201C_("^/a%z/"), 0);
        FREEZE = new EffectFillType(sprnuba.spr_u2156__u201C_("\u0006*\u0005=\u001a="), 2, sprxkr.spr_u2156__u201C_("J8i/v/"), 1);
        HOLD = new EffectFillType(sprnuba.spr_u2156__u201C_("\b7\f<"), 3, sprxkr.spr_u2156__u201C_("D%`."), 2);
        Transition = new EffectFillType(sprnuba.spr_u2156__u201C_("\u0014\n!\u00163\u00114\u0011/\u0016"), 4, sprxkr.spr_u2156__u201C_("X8m$\u007f#x#c$"), 3);
        EffectFillType[] effectFillTypeArray = new EffectFillType[5];
        effectFillTypeArray[0] = NONE;
        effectFillTypeArray[1] = REMOVE;
        effectFillTypeArray[2] = FREEZE;
        effectFillTypeArray[3] = HOLD;
        effectFillTypeArray[4] = Transition;
        spr_u2031_ = effectFillTypeArray;
    }

    public static EffectFillType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(EffectFillType.class, name);
    }

    public String getName() {
        return this.spr_u203C_;
    }
}

