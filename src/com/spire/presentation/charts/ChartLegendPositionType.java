/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprmcm
 *  com.spire.presentation.packages.sprwxo
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprmcm;
import com.spire.presentation.packages.sprwxo;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ChartLegendPositionType
extends recovery.build.EnumBase<ChartLegendPositionType> {
    public static final /* enum */ ChartLegendPositionType TOP;
    private int spr_u203C_;
    public static final /* enum */ ChartLegendPositionType NONE;
    public static final /* enum */ ChartLegendPositionType TOP_RIGHT;
    public static final /* enum */ ChartLegendPositionType BOTTOM;
    public static final /* enum */ ChartLegendPositionType LEFT;
    private String spr_u201D_;
    private static final /* synthetic */ ChartLegendPositionType[] spr_u2031_;
    public static final /* enum */ ChartLegendPositionType RIGHT;

    public static ChartLegendPositionType[] values() {
        return (ChartLegendPositionType[])spr_u2031_.clone();
    }

    private ChartLegendPositionType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }

    public static ChartLegendPositionType getChartLegendPositionTypeFromValue(long value) {
        int a;
        ChartLegendPositionType[] a2 = ChartLegendPositionType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprwxo.spr_u2156__u201C_("7hYo\u0018q\u001c'\ro\u0010tYt\ru\u0010i\u001eF\u0015n\u001ei\u0014b\u0017s"));
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    static {
        NONE = new ChartLegendPositionType(sprmcm.spr_u2156__u201C_("XwX}"), 0, sprwxo.spr_u2156__u201C_("7h\u0017b"), -1);
        BOTTOM = new ChartLegendPositionType(sprmcm.spr_u2156__u201C_("TwBlYu"), 1, "Bottom", 0);
        LEFT = new ChartLegendPositionType(sprwxo.spr_u2156__u201C_("5B?S"), 2, "Left", 1);
        RIGHT = new ChartLegendPositionType(sprmcm.spr_u2156__u201C_("j_\u007f^l"), 3, "Right", 2);
        TOP = new ChartLegendPositionType(sprwxo.spr_u2156__u201C_("S6W"), 4, "Top", 3);
        TOP_RIGHT = new ChartLegendPositionType(sprmcm.spr_u2156__u201C_("lYhIj_\u007f^l"), 5, sprwxo.spr_u2156__u201C_("S\u0016w&U\u0010`\u0011s"), 4);
        ChartLegendPositionType[] chartLegendPositionTypeArray = new ChartLegendPositionType[6];
        chartLegendPositionTypeArray[0] = NONE;
        chartLegendPositionTypeArray[1] = BOTTOM;
        chartLegendPositionTypeArray[2] = LEFT;
        chartLegendPositionTypeArray[3] = RIGHT;
        chartLegendPositionTypeArray[4] = TOP;
        chartLegendPositionTypeArray[5] = TOP_RIGHT;
        spr_u2031_ = chartLegendPositionTypeArray;
    }

    public String getName() {
        return this.spr_u201D_;
    }

    public static ChartLegendPositionType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ChartLegendPositionType.class, name);
    }
}

