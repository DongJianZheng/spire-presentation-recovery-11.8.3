/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprhxr
 *  com.spire.presentation.packages.sprwgaa
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprhxr;
import com.spire.presentation.packages.sprwgaa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ChartDataLabelPosition
extends recovery.build.EnumBase<ChartDataLabelPosition> {
    public static final /* enum */ ChartDataLabelPosition RIGHT;
    public static final /* enum */ ChartDataLabelPosition NULL;
    public static final /* enum */ ChartDataLabelPosition TOP;
    public static final /* enum */ ChartDataLabelPosition LEFT;
    public static final /* enum */ ChartDataLabelPosition OUTSIDE_END;
    public static final /* enum */ ChartDataLabelPosition CENTER;
    public static final /* enum */ ChartDataLabelPosition BOTTOM;
    private static final /* synthetic */ ChartDataLabelPosition[] spr_u203C_;
    public static final /* enum */ ChartDataLabelPosition INSIDE_END;
    public static final /* enum */ ChartDataLabelPosition NONE;
    public static final /* enum */ ChartDataLabelPosition BEST_FIT;
    private String spr_u201D_;
    public static final /* enum */ ChartDataLabelPosition INSIDE_BASE;
    private int spr_u2031_;

    public String getName() {
        return this.spr_u201D_;
    }

    private ChartDataLabelPosition(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }

    static {
        NULL = new ChartDataLabelPosition(sprhxr.spr_u2156__u201C_("?5=,"), 0, null, -1);
        BOTTOM = new ChartDataLabelPosition(sprwgaa.spr_u2156__u201C_("H\u001a^\u0001E\u0018"), 1, "Bottom", 0);
        BEST_FIT = new ChartDataLabelPosition(sprhxr.spr_u2156__u201C_("3%\"4.&84"), 2, sprwgaa.spr_u2156__u201C_("H0y!U\u0013c!"), 1);
        CENTER = new ChartDataLabelPosition(sprhxr.spr_u2156__u201C_("2%?442"), 3, sprwgaa.spr_u2156__u201C_("I0d!o'"), 2);
        INSIDE_BASE = new ChartDataLabelPosition(sprhxr.spr_u2156__u201C_(")?38$4?3!\"%"), 4, sprwgaa.spr_u2156__u201C_("\u001cd&c1o\nH4y0"), 3);
        INSIDE_END = new ChartDataLabelPosition(sprhxr.spr_u2156__u201C_("8.\")5%.%?$"), 5, sprwgaa.spr_u2156__u201C_("C;y<n0U\u0010d1"), 4);
        LEFT = new ChartDataLabelPosition(sprhxr.spr_u2156__u201C_("=%74"), 6, "Left", 5);
        OUTSIDE_END = new ChartDataLabelPosition(sprwgaa.spr_u2156__u201C_("\u001a_\u0001Y\u001cN\u0010U\u0010D\u0011"), 7, sprhxr.spr_u2156__u201C_("/\u0004\u0014\u0002\t\u0015\u0005.%\u001f\u0004"), 6);
        RIGHT = new ChartDataLabelPosition(sprwgaa.spr_u2156__u201C_("\u0007C\u0012B\u0001"), 8, "Right", 7);
        TOP = new ChartDataLabelPosition(sprhxr.spr_u2156__u201C_("4>0"), 9, "Top", 8);
        NONE = new ChartDataLabelPosition(sprwgaa.spr_u2156__u201C_("D\u001aD\u0010"), 10, sprhxr.spr_u2156__u201C_("?\u000f\u001f\u0005"), 9);
        ChartDataLabelPosition[] chartDataLabelPositionArray = new ChartDataLabelPosition[11];
        chartDataLabelPositionArray[0] = NULL;
        chartDataLabelPositionArray[1] = BOTTOM;
        chartDataLabelPositionArray[2] = BEST_FIT;
        chartDataLabelPositionArray[3] = CENTER;
        chartDataLabelPositionArray[4] = INSIDE_BASE;
        chartDataLabelPositionArray[5] = INSIDE_END;
        chartDataLabelPositionArray[6] = LEFT;
        chartDataLabelPositionArray[7] = OUTSIDE_END;
        chartDataLabelPositionArray[8] = RIGHT;
        chartDataLabelPositionArray[9] = TOP;
        chartDataLabelPositionArray[10] = NONE;
        spr_u203C_ = chartDataLabelPositionArray;
    }

    public static ChartDataLabelPosition[] values() {
        return (ChartDataLabelPosition[])spr_u203C_.clone();
    }

    public int getValue() {
        return this.spr_u2031_;
    }

    public static boolean spr_u2526__u3027_(int value) {
        int a;
        ChartDataLabelPosition[] a2 = ChartDataLabelPosition.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == -1) {
                return false;
            }
            if (value == a2[a].getValue()) {
                return true;
            }
            n = ++a;
        }
        return false;
    }

    public static ChartDataLabelPosition getChartDataLabelPositionFromValue(long value) {
        int a;
        ChartDataLabelPosition[] a2 = ChartDataLabelPosition.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprwgaa.spr_u2156__u201C_("D:*=k#ou~=c&*&~'c;m\u0014f<m;g0d!"));
    }

    public static ChartDataLabelPosition valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ChartDataLabelPosition.class, name);
    }
}
