/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprjxl
 *  com.spire.presentation.packages.sprvsq
 */
package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprjxl;
import com.spire.presentation.packages.sprvsq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class BlendMode
extends recovery.build.EnumBase<BlendMode> {
    private int spr_u203C_;
    public static final /* enum */ BlendMode OVERLAY;
    private String spr_u201D_;
    public static final /* enum */ BlendMode SCREEN;
    public static final /* enum */ BlendMode MULTIPLY;
    private static final /* synthetic */ BlendMode[] spr_u2031_;
    public static final /* enum */ BlendMode DARKEN;
    public static final /* enum */ BlendMode LIGHTEN;
    public static final /* enum */ BlendMode NONE;

    public String getName() {
        return this.spr_u201D_;
    }

    public static BlendMode[] values() {
        return (BlendMode[])spr_u2031_.clone();
    }

    static {
        DARKEN = new BlendMode(sprjxl.spr_u2156__u201C_("%B3H$M"), 0, sprvsq.spr_u2156__u201C_("'B\u0011H\u0006M"), 0);
        LIGHTEN = new BlendMode(sprjxl.spr_u2156__u201C_("O(D)W$M"), 1, sprvsq.spr_u2156__u201C_("o\nD\u000bW\u0006M"), 1);
        MULTIPLY = new BlendMode(sprjxl.spr_u2156__u201C_(",V-W(S-Z"), 2, sprvsq.spr_u2156__u201C_(".V\u000fW\nS\u000fZ"), 2);
        OVERLAY = new BlendMode(sprjxl.spr_u2156__u201C_("L7F3O Z"), 3, sprvsq.spr_u2156__u201C_("l\u0015F\u0011O\u0002Z"), 3);
        SCREEN = new BlendMode(sprjxl.spr_u2156__u201C_("2@3F$M"), 4, sprvsq.spr_u2156__u201C_("0@\u0011F\u0006M"), 4);
        NONE = new BlendMode(sprjxl.spr_u2156__u201C_("/L/F"), 5, sprvsq.spr_u2156__u201C_("-L\rF"), 5);
        BlendMode[] blendModeArray = new BlendMode[6];
        blendModeArray[0] = DARKEN;
        blendModeArray[1] = LIGHTEN;
        blendModeArray[2] = MULTIPLY;
        blendModeArray[3] = OVERLAY;
        blendModeArray[4] = SCREEN;
        blendModeArray[5] = NONE;
        spr_u2031_ = blendModeArray;
    }

    public static BlendMode getBlendModeFromValue(long value) {
        int a;
        BlendMode[] a2 = BlendMode.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprjxl.spr_u2156__u201C_("/lAk\u0000u\u0004#\u0015k\bpAp\u0018n\u0003l\rl\u0006z5z\u0011f"));
    }

    public static BlendMode valueOf(String name) {
        return recovery.build.EnumBase.valueOf(BlendMode.class, name);
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    private BlendMode(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }
}

