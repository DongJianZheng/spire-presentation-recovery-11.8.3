/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprmqr
 *  com.spire.presentation.packages.sprpdaa
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprmqr;
import com.spire.presentation.packages.sprpdaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ChartCrossesType
extends recovery.build.EnumBase<ChartCrossesType> {
    public static final /* enum */ ChartCrossesType AXIS_CROSSES_AT_ZERO = new ChartCrossesType(sprpdaa.spr_u2156__u201C_("<\u00184\u0013\"\u0003/\u000f.\u00138\u0013\"\u0001)\u001f'\u0005/\u000f"), 0, sprmqr.spr_u2156__u201C_("\u0007G/L\u0019|4P5L#L\u0019~2`\u001cZ4P"), 0);
    private String spr_u203C_;
    private static final /* synthetic */ ChartCrossesType[] spr_u201D_;
    public static final /* enum */ ChartCrossesType MAXIMUM = new ChartCrossesType(sprpdaa.spr_u2156__u201C_("\r<\u00184\r(\r"), 1, sprmqr.spr_u2156__u201C_("r'G/R3R"), 1);
    private int spr_u2031_;
    public static final /* enum */ ChartCrossesType CUSTOM = new ChartCrossesType(sprpdaa.spr_u2156__u201C_(">\u0015.\u00142\r"), 2, sprmqr.spr_u2156__u201C_("\u0005J5K)R"), 2);

    public static ChartCrossesType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ChartCrossesType.class, name);
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public String getName() {
        return this.spr_u203C_;
    }

    static {
        ChartCrossesType[] chartCrossesTypeArray = new ChartCrossesType[3];
        chartCrossesTypeArray[0] = AXIS_CROSSES_AT_ZERO;
        chartCrossesTypeArray[1] = MAXIMUM;
        chartCrossesTypeArray[2] = CUSTOM;
        spr_u201D_ = chartCrossesTypeArray;
    }

    public static ChartCrossesType getChartCrossesTypeFromValue(long value) {
        int a;
        ChartCrossesType[] a2 = ChartCrossesType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprpdaa.spr_u2156__u201C_("3/](\u001c6\u0018`\t(\u00143]3\t2\u0014.\u001a\u0001\u0011)\u001a.\u0010%\u00134"));
    }

    public static ChartCrossesType[] values() {
        return (ChartCrossesType[])spr_u201D_.clone();
    }

    private ChartCrossesType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2031_ = value;
    }
}

