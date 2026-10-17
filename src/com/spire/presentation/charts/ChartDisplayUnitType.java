/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.spruzy
 *  com.spire.presentation.packages.sprytf
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.spruzy;
import com.spire.presentation.packages.sprytf;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ChartDisplayUnitType
extends recovery.build.EnumBase<ChartDisplayUnitType> {
    private String spr_u203C_;
    public static final /* enum */ ChartDisplayUnitType MILLIONS;
    public static final /* enum */ ChartDisplayUnitType THOUSANDS;
    public static final /* enum */ ChartDisplayUnitType TEN_MILLIONS;
    public static final /* enum */ ChartDisplayUnitType TRILLIONS;
    public static final /* enum */ ChartDisplayUnitType PERCENTAGE;
    public static final /* enum */ ChartDisplayUnitType NONE;
    public static final /* enum */ ChartDisplayUnitType HUNDREDS;
    private int spr_u201D_;
    public static final /* enum */ ChartDisplayUnitType HUNDRED_MILLIONS;
    public static final /* enum */ ChartDisplayUnitType TEN_THOUSANDS;
    public static final /* enum */ ChartDisplayUnitType HUNDRED_THOUSANDS;
    public static final /* enum */ ChartDisplayUnitType BILLIONS;
    private static final /* synthetic */ ChartDisplayUnitType[] spr_u2031_;

    public static ChartDisplayUnitType getChartDisplayUnitTypeFromValue(long value) {
        int a;
        ChartDisplayUnitType[] a2 = ChartDisplayUnitType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spruzy.spr_u2156__u201C_("+dEc\u0004}\u0000+\u0011c\fxEx\u0011y\fe\u0002J\tb\u0002e\bn\u000b\u007f"));
    }

    static {
        NONE = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("D)D#"), 0, spruzy.spr_u2156__u201C_("+d\u000bn"), 0);
        HUNDREDS = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("B3D\"X#N5"), 1, spruzy.spr_u2156__u201C_("-~\u000bo\u0017n\u0001x"), 1);
        THOUSANDS = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("2B)_5K(N5"), 2, spruzy.spr_u2156__u201C_("_\rd\u0010x\u0004e\u0001x"), 2);
        TEN_THOUSANDS = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("2O(U2B)_5K(N5"), 3, spruzy.spr_u2156__u201C_("_\u0000e:_\rd\u0010x\u0004e\u0001x"), 3);
        HUNDRED_THOUSANDS = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("._(N4O\"U2B)_5K(N5"), 4, spruzy.spr_u2156__u201C_("C\u0010e\u0001y\u0000o:_\rd\u0010x\u0004e\u0001x"), 4);
        MILLIONS = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("G/F*C)D5"), 5, spruzy.spr_u2156__u201C_("(b\tg\fd\u000bx"), 5);
        TEN_MILLIONS = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("^#D9G/F*C)D5"), 6, spruzy.spr_u2156__u201C_("1n\u000bT(b\tg\fd\u000bx"), 6);
        HUNDRED_MILLIONS = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("B3D\"X#N9G/F*C)D5"), 7, spruzy.spr_u2156__u201C_("-~\u000bo\u0017n\u0001T(b\tg\fd\u000bx"), 7);
        BILLIONS = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("H/F*C)D5"), 8, spruzy.spr_u2156__u201C_("'b\tg\fd\u000bx"), 8);
        TRILLIONS = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("2X/F*C)D5"), 9, spruzy.spr_u2156__u201C_("_\u0017b\tg\fd\u000bx"), 9);
        PERCENTAGE = new ChartDisplayUnitType(sprytf.spr_u2156__u201C_("Z#X%O(^'M#"), 10, spruzy.spr_u2156__u201C_("5n\u0017h\u0000e\u0011j\u0002n"), 10);
        ChartDisplayUnitType[] chartDisplayUnitTypeArray = new ChartDisplayUnitType[11];
        chartDisplayUnitTypeArray[0] = NONE;
        chartDisplayUnitTypeArray[1] = HUNDREDS;
        chartDisplayUnitTypeArray[2] = THOUSANDS;
        chartDisplayUnitTypeArray[3] = TEN_THOUSANDS;
        chartDisplayUnitTypeArray[4] = HUNDRED_THOUSANDS;
        chartDisplayUnitTypeArray[5] = MILLIONS;
        chartDisplayUnitTypeArray[6] = TEN_MILLIONS;
        chartDisplayUnitTypeArray[7] = HUNDRED_MILLIONS;
        chartDisplayUnitTypeArray[8] = BILLIONS;
        chartDisplayUnitTypeArray[9] = TRILLIONS;
        chartDisplayUnitTypeArray[10] = PERCENTAGE;
        spr_u2031_ = chartDisplayUnitTypeArray;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    public static ChartDisplayUnitType[] values() {
        return (ChartDisplayUnitType[])spr_u2031_.clone();
    }

    private ChartDisplayUnitType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u201D_ = value;
    }

    public static ChartDisplayUnitType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ChartDisplayUnitType.class, name);
    }
}

