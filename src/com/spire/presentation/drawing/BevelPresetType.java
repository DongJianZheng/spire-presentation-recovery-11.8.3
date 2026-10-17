/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprfhfa
 *  com.spire.presentation.packages.sprksf
 */
package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprfhfa;
import com.spire.presentation.packages.sprksf;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class BevelPresetType
extends recovery.build.EnumBase<BevelPresetType> {
    public static final /* enum */ BevelPresetType COOL_SLANT;
    public static final /* enum */ BevelPresetType CONVEX;
    public static final /* enum */ BevelPresetType ART_DECO;
    public static final /* enum */ BevelPresetType CIRCLE;
    public static final /* enum */ BevelPresetType SLOPE;
    private static final /* synthetic */ BevelPresetType[] spr_u203C_;
    public static final /* enum */ BevelPresetType RELAXED_INSET;
    private int spr_u201D_;
    public static final /* enum */ BevelPresetType DIVOT;
    public static final /* enum */ BevelPresetType SOFT_ROUND;
    public static final /* enum */ BevelPresetType RIBLET;
    public static final /* enum */ BevelPresetType HARD_EDGE;
    private String spr_u2031_;
    public static final /* enum */ BevelPresetType NONE;
    public static final /* enum */ BevelPresetType ANGLE;
    public static final /* enum */ BevelPresetType CROSS;

    public static BevelPresetType[] values() {
        return (BevelPresetType[])spr_u203C_.clone();
    }

    static {
        NONE = new BevelPresetType(sprksf.spr_u2156__u201C_("5\u000b5\u0001"), 0, sprfhfa.spr_u2156__u201C_("e9E3"), -1);
        ANGLE = new BevelPresetType(sprksf.spr_u2156__u201C_("\u00055\u00037\u0001"), 1, sprfhfa.spr_u2156__u201C_("\u0017E1G3"), 0);
        ART_DECO = new BevelPresetType(sprksf.spr_u2156__u201C_(":\u0016/\u001b?\u00018\u000b"), 2, sprfhfa.spr_u2156__u201C_("j$_\to3H9"), 1);
        CIRCLE = new BevelPresetType(sprksf.spr_u2156__u201C_("8\r)\u00077\u0001"), 3, sprfhfa.spr_u2156__u201C_("h?Y5G3"), 2);
        CONVEX = new BevelPresetType(sprksf.spr_u2156__u201C_("8\u000b5\u0012>\u001c"), 4, sprfhfa.spr_u2156__u201C_("h9E N."), 3);
        COOL_SLANT = new BevelPresetType(sprksf.spr_u2156__u201C_("8\u000b4\b$\u00177\u00055\u0010"), 5, sprfhfa.spr_u2156__u201C_("h9D:t\u0005G7E\""), 4);
        CROSS = new BevelPresetType(sprksf.spr_u2156__u201C_("\u0007)\u000b(\u0017"), 6, sprfhfa.spr_u2156__u201C_("\u0015Y9X%"), 5);
        DIVOT = new BevelPresetType(sprksf.spr_u2156__u201C_("\u00002\u00124\u0010"), 7, sprfhfa.spr_u2156__u201C_("\u0012B D\""), 6);
        HARD_EDGE = new BevelPresetType(sprksf.spr_u2156__u201C_("\f:\u0016?\u001b>\u0000<\u0001"), 8, sprfhfa.spr_u2156__u201C_("\u001eJ$O\tn2L3"), 7);
        RELAXED_INSET = new BevelPresetType(sprksf.spr_u2156__u201C_("\u0016>\b:\u001c>\u0000$\r5\u0017>\u0010"), 9, sprfhfa.spr_u2156__u201C_("\u0004N:J.N2t\u001fE%N\""), 8);
        RIBLET = new BevelPresetType(sprksf.spr_u2156__u201C_(")\r9\b>\u0010"), 10, sprfhfa.spr_u2156__u201C_("y?I:N\""), 9);
        SLOPE = new BevelPresetType(sprksf.spr_u2156__u201C_("\u00177\u000b+\u0001"), 11, sprfhfa.spr_u2156__u201C_("\u0005G9[3"), 10);
        SOFT_ROUND = new BevelPresetType(sprksf.spr_u2156__u201C_("(\u000b=\u0010$\u00164\u00115\u0000"), 12, sprfhfa.spr_u2156__u201C_("x9M\"t\u0004D#E2"), 11);
        BevelPresetType[] bevelPresetTypeArray = new BevelPresetType[13];
        bevelPresetTypeArray[0] = NONE;
        bevelPresetTypeArray[1] = ANGLE;
        bevelPresetTypeArray[2] = ART_DECO;
        bevelPresetTypeArray[3] = CIRCLE;
        bevelPresetTypeArray[4] = CONVEX;
        bevelPresetTypeArray[5] = COOL_SLANT;
        bevelPresetTypeArray[6] = CROSS;
        bevelPresetTypeArray[7] = DIVOT;
        bevelPresetTypeArray[8] = HARD_EDGE;
        bevelPresetTypeArray[9] = RELAXED_INSET;
        bevelPresetTypeArray[10] = RIBLET;
        bevelPresetTypeArray[11] = SLOPE;
        bevelPresetTypeArray[12] = SOFT_ROUND;
        spr_u203C_ = bevelPresetTypeArray;
    }

    public String getName() {
        return this.spr_u2031_;
    }

    public static BevelPresetType getBevelPresetTypeFromValue(long value) {
        int a;
        BevelPresetType[] a2 = BevelPresetType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprksf.spr_u2156__u201C_("5+[,\u001a2\u001ed\u000f,\u00127[7\u0002)\u0019+\u0017+\u001c=/=\u000b!"));
    }

    private BevelPresetType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static BevelPresetType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(BevelPresetType.class, name);
    }

    public int getValue() {
        return this.spr_u201D_;
    }
}

