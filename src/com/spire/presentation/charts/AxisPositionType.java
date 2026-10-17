/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.spreip
 *  com.spire.presentation.packages.sprrbfa
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spreip;
import com.spire.presentation.packages.sprrbfa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class AxisPositionType
extends recovery.build.EnumBase<AxisPositionType> {
    private static final /* synthetic */ AxisPositionType[] spr_u203C_;
    public static final /* enum */ AxisPositionType RIGHT;
    public static final /* enum */ AxisPositionType TOP;
    private String spr_u201D_;
    private int spr_u2031_;
    public static final /* enum */ AxisPositionType BOTTOM;
    public static final /* enum */ AxisPositionType LEFT;

    public static AxisPositionType[] values() {
        return (AxisPositionType[])spr_u203C_.clone();
    }

    public static AxisPositionType getAxisPositionTypeFromValue(long value) {
        int a;
        AxisPositionType[] a2 = AxisPositionType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spreip.spr_u2156__u201C_("ZN4IuWq\u0001`I}R4R`S}Os`xHsOyDzU"));
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public static AxisPositionType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(AxisPositionType.class, name);
    }

    private AxisPositionType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    static {
        BOTTOM = new AxisPositionType(sprrbfa.spr_u2156__u201C_("w=a&z?"), 0, "Bottom", 0);
        LEFT = new AxisPositionType(spreip.spr_u2156__u201C_("XdRu"), 1, "Left", 1);
        RIGHT = new AxisPositionType(sprrbfa.spr_u2156__u201C_(" |5}&"), 2, "Right", 2);
        TOP = new AxisPositionType(spreip.spr_u2156__u201C_("u[q"), 3, "Top", 3);
        AxisPositionType[] axisPositionTypeArray = new AxisPositionType[4];
        axisPositionTypeArray[0] = BOTTOM;
        axisPositionTypeArray[1] = LEFT;
        axisPositionTypeArray[2] = RIGHT;
        axisPositionTypeArray[3] = TOP;
        spr_u203C_ = axisPositionTypeArray;
    }

    public int getValue() {
        return this.spr_u2031_;
    }
}

