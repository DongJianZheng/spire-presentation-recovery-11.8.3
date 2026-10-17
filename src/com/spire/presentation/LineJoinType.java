/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprebz
 *  com.spire.presentation.packages.sprrzp
 */
package com.spire.presentation;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprebz;
import com.spire.presentation.packages.sprrzp;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class LineJoinType
extends recovery.build.EnumBase<LineJoinType> {
    private byte spr_u203C_;
    public static final /* enum */ LineJoinType MITER;
    public static final /* enum */ LineJoinType NONE;
    private String spr_u201D_;
    public static final /* enum */ LineJoinType BEVEL;
    private static final /* synthetic */ LineJoinType[] spr_u2031_;
    public static final /* enum */ LineJoinType ROUND;

    public static LineJoinType getLineJoinTypeFromValue(long value) {
        int a;
        LineJoinType[] a2 = LineJoinType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprrzp.spr_u2156__u201C_("k[\u0005\\DB@\u0014Q\\LG\u0005GQFLZBuI]BZHQK@"));
    }

    public byte getValue() {
        return this.spr_u203C_;
    }

    public String getName() {
        return this.spr_u201D_;
    }

    private LineJoinType(String enumName, int ordinal, String displayName, byte value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    static {
        NONE = new LineJoinType(sprebz.spr_u2156__u201C_("\u007f6\u007f<"), 0, sprrzp.spr_u2156__u201C_("k[KQ"), (byte)-1);
        ROUND = new LineJoinType(sprebz.spr_u2156__u201C_("+~,\u007f="), 1, sprrzp.spr_u2156__u201C_("fJAKP"), (byte)0);
        BEVEL = new LineJoinType(sprebz.spr_u2156__u201C_(";t/t5"), 2, sprrzp.spr_u2156__u201C_("v@B@X"), (byte)1);
        MITER = new LineJoinType(sprebz.spr_u2156__u201C_("4x-t+"), 3, sprrzp.spr_u2156__u201C_("yL@@F"), (byte)2);
        LineJoinType[] lineJoinTypeArray = new LineJoinType[4];
        lineJoinTypeArray[0] = NONE;
        lineJoinTypeArray[1] = ROUND;
        lineJoinTypeArray[2] = BEVEL;
        lineJoinTypeArray[3] = MITER;
        spr_u2031_ = lineJoinTypeArray;
    }

    public static LineJoinType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(LineJoinType.class, name);
    }

    public static LineJoinType[] values() {
        return (LineJoinType[])spr_u2031_.clone();
    }
}
