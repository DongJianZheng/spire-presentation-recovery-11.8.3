/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdfp
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprpaba
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprdfp;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprpaba;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ChartMarkerType
extends recovery.build.EnumBase<ChartMarkerType> {
    private static final /* synthetic */ ChartMarkerType[] spr_u203C_;
    public static final /* enum */ ChartMarkerType X;
    public static final /* enum */ ChartMarkerType PICTURE;
    public static final /* enum */ ChartMarkerType STAR;
    public static final /* enum */ ChartMarkerType UN_DEFINED;
    public static final /* enum */ ChartMarkerType SQUARE;
    public static final /* enum */ ChartMarkerType TRIANGLE;
    public static final /* enum */ ChartMarkerType DIAMOND;
    public static final /* enum */ ChartMarkerType DOT;
    private int spr_u201D_;
    private String spr_u2031_;
    public static final /* enum */ ChartMarkerType NONE;
    public static final /* enum */ ChartMarkerType CIRCLE;
    public static final /* enum */ ChartMarkerType DASH;
    public static final /* enum */ ChartMarkerType PLUS;

    public String getName() {
        return this.spr_u2031_;
    }

    public int getValue() {
        return this.spr_u201D_;
    }

    public static ChartMarkerType[] values() {
        return (ChartMarkerType[])spr_u203C_.clone();
    }

    private ChartMarkerType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u201D_ = value;
    }

    public static ChartMarkerType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ChartMarkerType.class, name);
    }

    static {
        UN_DEFINED = new ChartMarkerType(sprdfp.spr_u2156__u201C_("f}lwvuz}vw"), 0, sprpaba.spr_u2156__u201C_("^ITcnAbInC"), -1);
        CIRCLE = new ChartMarkerType(sprdfp.spr_u2156__u201C_("pzap\u007fv"), 1, sprpaba.spr_u2156__u201C_("HNyDgB"), 0);
        DASH = new ChartMarkerType(sprdfp.spr_u2156__u201C_("wr`{"), 2, sprpaba.spr_u2156__u201C_("OFxO"), 1);
        DIAMOND = new ChartMarkerType(sprdfp.spr_u2156__u201C_("wzr~|}w"), 3, sprpaba.spr_u2156__u201C_("cbFfHeC"), 2);
        DOT = new ChartMarkerType(sprdfp.spr_u2156__u201C_("w|g"), 4, sprpaba.spr_u2156__u201C_("cdS"), 3);
        NONE = new ChartMarkerType(sprdfp.spr_u2156__u201C_("}|}v"), 5, sprpaba.spr_u2156__u201C_("EHeB"), 4);
        PICTURE = new ChartMarkerType(sprdfp.spr_u2156__u201C_("czpgfav"), 6, sprpaba.spr_u2156__u201C_("wbD\u007fRyB"), 5);
        PLUS = new ChartMarkerType(sprdfp.spr_u2156__u201C_("c\u007ff`"), 7, sprpaba.spr_u2156__u201C_("[K~T"), 6);
        SQUARE = new ChartMarkerType(sprdfp.spr_u2156__u201C_("`bfrav"), 8, sprpaba.spr_u2156__u201C_("XV~FyB"), 7);
        STAR = new ChartMarkerType(sprdfp.spr_u2156__u201C_("`gra"), 9, sprpaba.spr_u2156__u201C_("XSjU"), 8);
        TRIANGLE = new ChartMarkerType(sprdfp.spr_u2156__u201C_("gazr}t\u007fv"), 10, sprpaba.spr_u2156__u201C_("_UbFe@gB"), 9);
        X = new ChartMarkerType("X", 11, "X", 10);
        ChartMarkerType[] chartMarkerTypeArray = new ChartMarkerType[12];
        chartMarkerTypeArray[0] = UN_DEFINED;
        chartMarkerTypeArray[1] = CIRCLE;
        chartMarkerTypeArray[2] = DASH;
        chartMarkerTypeArray[3] = DIAMOND;
        chartMarkerTypeArray[4] = DOT;
        chartMarkerTypeArray[5] = NONE;
        chartMarkerTypeArray[6] = PICTURE;
        chartMarkerTypeArray[7] = PLUS;
        chartMarkerTypeArray[8] = SQUARE;
        chartMarkerTypeArray[9] = STAR;
        chartMarkerTypeArray[10] = TRIANGLE;
        chartMarkerTypeArray[11] = X;
        spr_u203C_ = chartMarkerTypeArray;
    }

    public static ChartMarkerType getChartMarkerTypeFromValue(long value) {
        int a;
        ChartMarkerType[] a2 = ChartMarkerType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprdfp.spr_u2156__u201C_("}\\\u0013[REV\u0013G[Z@\u0013@GAZ]Tr_ZT]^V]G"));
    }
}

