/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprali
 *  com.spire.presentation.packages.sprboj
 *  com.spire.presentation.packages.sprdmia
 */
package com.spire.presentation.charts;

import com.spire.presentation.packages.sprali;
import com.spire.presentation.packages.sprboj;
import com.spire.presentation.packages.sprdmia;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TrendlineSimpleType
extends recovery.build.EnumBase<TrendlineSimpleType> {
    private static final /* synthetic */ TrendlineSimpleType[] spr_u203C_;
    public static final /* enum */ TrendlineSimpleType LINEAR;
    public static final /* enum */ TrendlineSimpleType MOVING_AVERAGE;
    public static final /* enum */ TrendlineSimpleType EXPONENTIAL;
    public static final /* enum */ TrendlineSimpleType LOGARITHMIC;
    public static final /* enum */ TrendlineSimpleType POLYNOMIAL;
    private String spr_u201D_;
    private int spr_u2031_;
    public static final /* enum */ TrendlineSimpleType POWER;

    public int getValue() {
        return this.spr_u2031_;
    }

    static {
        EXPONENTIAL = new TrendlineSimpleType(sprboj.spr_u2156__u201C_("OpZgDmD|CiF"), 0, sprali.spr_u2156__u201C_("(e=r#x#i$|!"), 0);
        LINEAR = new TrendlineSimpleType(sprboj.spr_u2156__u201C_("dCfOiX"), 1, sprali.spr_u2156__u201C_("q$s(|?"), 1);
        LOGARITHMIC = new TrendlineSimpleType(sprboj.spr_u2156__u201C_("FgMiXa^`GaI"), 2, sprali.spr_u2156__u201C_("!r*|?t9u t."), 2);
        MOVING_AVERAGE = new TrendlineSimpleType(sprboj.spr_u2156__u201C_("eE~CfMwK~OzKoO"), 3, sprali.spr_u2156__u201C_("p\"k$s*b,k(o,z("), 3);
        POLYNOMIAL = new TrendlineSimpleType(sprboj.spr_u2156__u201C_("xEdSfEeCiF"), 4, sprali.spr_u2156__u201C_("m\"q4s\"p$|!"), 4);
        POWER = new TrendlineSimpleType(sprboj.spr_u2156__u201C_("Zg]mX"), 5, sprali.spr_u2156__u201C_("=r:x?"), 5);
        TrendlineSimpleType[] trendlineSimpleTypeArray = new TrendlineSimpleType[6];
        trendlineSimpleTypeArray[0] = EXPONENTIAL;
        trendlineSimpleTypeArray[1] = LINEAR;
        trendlineSimpleTypeArray[2] = LOGARITHMIC;
        trendlineSimpleTypeArray[3] = MOVING_AVERAGE;
        trendlineSimpleTypeArray[4] = POLYNOMIAL;
        trendlineSimpleTypeArray[5] = POWER;
        spr_u203C_ = trendlineSimpleTypeArray;
    }

    public static TrendlineSimpleType[] values() {
        return (TrendlineSimpleType[])spr_u203C_.clone();
    }

    public static TrendlineSimpleType valueOf(String name) {
        return recovery.build.EnumBase.valueOf(TrendlineSimpleType.class, name);
    }

    public static TrendlineSimpleType getTrendlineSimpleTypeFromValue(long value) {
        int a;
        TrendlineSimpleType[] a2 = TrendlineSimpleType.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].getValue()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprboj.spr_u2156__u201C_("fe\bbI|M*\\bAy\by\\xAdOKDcOdEoF~"));
    }

    public String getName() {
        return this.spr_u201D_;
    }

    private TrendlineSimpleType(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2031_ = value;
    }
}

