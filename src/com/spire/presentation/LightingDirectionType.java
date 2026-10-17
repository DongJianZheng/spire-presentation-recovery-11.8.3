/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprtkfa
 *  com.spire.presentation.packages.sprujaa
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprtkfa;
import com.spire.presentation.packages.sprujaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class LightingDirectionType
extends recovery.build.EnumBase<LightingDirectionType> {
    public static final /* enum */ LightingDirectionType RIGHT;
    public static final /* enum */ LightingDirectionType BOTTOM_LEFT;
    private int spr_u203C_;
    public static final /* enum */ LightingDirectionType BOTTOM;
    public static final /* enum */ LightingDirectionType TOP_RIGHT;
    public static final /* enum */ LightingDirectionType TOP_LEFT;
    private String spr_u201D_;
    public static final /* enum */ LightingDirectionType NONE;
    public static final /* enum */ LightingDirectionType BOTTOM_RIGHT;
    private static final /* synthetic */ LightingDirectionType[] spr_u2031_;
    public static final /* enum */ LightingDirectionType LEFT;
    public static final /* enum */ LightingDirectionType TOP;

    public static LightingDirectionType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(LightingDirectionType.class, name);
    }

    static {
        NONE = new LightingDirectionType(sprtkfa.spr_u2156__u201C_("<K<A"), 0, sprujaa.spr_u2156__u201C_("\u0004\u0004$\u000e"), -1);
        TOP_LEFT = new LightingDirectionType(sprtkfa.spr_u2156__u201C_("&K\"[>A4P"), 1, sprujaa.spr_u2156__u201C_("\u001e\u0004:4\u0006\u000e,\u001f"), 0);
        TOP = new LightingDirectionType(sprtkfa.spr_u2156__u201C_("P=T"), 2, "Top", 1);
        TOP_RIGHT = new LightingDirectionType(sprujaa.spr_u2156__u201C_("?\u0005;\u00159\u0003,\u0002?"), 3, sprtkfa.spr_u2156__u201C_("P\u001dt-V\u001bc\u001ap"), 2);
        RIGHT = new LightingDirectionType(sprujaa.spr_u2156__u201C_("9\u0003,\u0002?"), 4, "Right", 3);
        BOTTOM_RIGHT = new LightingDirectionType(sprtkfa.spr_u2156__u201C_("0K&P=I-V;C:P"), 5, sprujaa.spr_u2156__u201C_("\b\u0004>\u001f%\u0006\u00159#\f\"\u001f"), 4);
        BOTTOM = new LightingDirectionType(sprtkfa.spr_u2156__u201C_("0K&P=I"), 6, "Bottom", 5);
        BOTTOM_LEFT = new LightingDirectionType(sprujaa.spr_u2156__u201C_(")\u0005?\u001e$\u00074\u0006.\f?"), 7, sprtkfa.spr_u2156__u201C_("F\u001dp\u0006k\u001f[>a\u0014p"), 6);
        LEFT = new LightingDirectionType(sprujaa.spr_u2156__u201C_("\u0006.\f?"), 8, "Left", 7);
        LightingDirectionType[] lightingDirectionTypeArray = new LightingDirectionType[9];
        lightingDirectionTypeArray[0] = NONE;
        lightingDirectionTypeArray[1] = TOP_LEFT;
        lightingDirectionTypeArray[2] = TOP;
        lightingDirectionTypeArray[3] = TOP_RIGHT;
        lightingDirectionTypeArray[4] = RIGHT;
        lightingDirectionTypeArray[5] = BOTTOM_RIGHT;
        lightingDirectionTypeArray[6] = BOTTOM;
        lightingDirectionTypeArray[7] = BOTTOM_LEFT;
        lightingDirectionTypeArray[8] = LEFT;
        spr_u2031_ = lightingDirectionTypeArray;
    }

    public static LightingDirectionType[] values() {
        return (LightingDirectionType[])spr_u2031_.clone();
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public static LightingDirectionType getLightingDirectionTypeFromValue(long value) {
        int a;
        LightingDirectionType[] a2 = LightingDirectionType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprtkfa.spr_u2156__u201C_("<kRl\u0013r\u0017$\u0006l\u001bwRw\u0006v\u001bj\u0015E\u001em\u0015j\u001fa\u001cp"));
    }

    private LightingDirectionType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public int getValue() {
        return this.spr_u203C_;
    }
}

