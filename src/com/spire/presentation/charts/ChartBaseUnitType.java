/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprreha
 *  com.spire.presentation.packages.sprrhf
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprreha;
import com.spire.presentation.packages.sprrhf;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ChartBaseUnitType
extends recovery.build.EnumBase<ChartBaseUnitType> {
    private int spr_u203C_;
    public static final /* enum */ ChartBaseUnitType MONTHS;
    public static final /* enum */ ChartBaseUnitType AUTO;
    private String spr_u201D_;
    public static final /* enum */ ChartBaseUnitType YEARS;
    private static final /* synthetic */ ChartBaseUnitType[] spr_u2031_;
    public static final /* enum */ ChartBaseUnitType DAYS;

    public static ChartBaseUnitType getChartBaseUnitTypeFromValue(int value) {
        int a;
        ChartBaseUnitType[] a2 = ChartBaseUnitType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprrhf.spr_u2156__u201C_("\u001a<t;5%1s ;= t ->6<8<3*\u0000*$6"));
    }

    public static ChartBaseUnitType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(ChartBaseUnitType.class, name);
    }

    public int getValue() {
        return this.spr_u203C_;
    }

    static {
        DAYS = new ChartBaseUnitType(sprreha.spr_u2156__u201C_("(\u00185\n"), 0, sprrhf.spr_u2156__u201C_("\u00102- "), 0);
        MONTHS = new ChartBaseUnitType(sprreha.spr_u2156__u201C_("!\u0016\"\r$\n"), 1, sprrhf.spr_u2156__u201C_("\u0019<:'< "), 1);
        YEARS = new ChartBaseUnitType(sprreha.spr_u2156__u201C_("\u0000)\u0018>\n"), 2, sprrhf.spr_u2156__u201C_("\n12& "), 2);
        AUTO = new ChartBaseUnitType(sprreha.spr_u2156__u201C_("-\f8\u0016"), 3, sprrhf.spr_u2156__u201C_("\u0015& <"), -1);
        ChartBaseUnitType[] chartBaseUnitTypeArray = new ChartBaseUnitType[4];
        chartBaseUnitTypeArray[0] = DAYS;
        chartBaseUnitTypeArray[1] = MONTHS;
        chartBaseUnitTypeArray[2] = YEARS;
        chartBaseUnitTypeArray[3] = AUTO;
        spr_u2031_ = chartBaseUnitTypeArray;
    }

    public static ChartBaseUnitType[] values() {
        return (ChartBaseUnitType[])spr_u2031_.clone();
    }

    public String getName() {
        return this.spr_u201D_;
    }

    private ChartBaseUnitType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u203C_ = value;
    }
}

