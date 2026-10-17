/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcdh
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprmnja
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcdh;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprmnja;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprtmr
extends recovery.build.EnumBase<sprtmr> {
    public static final /* enum */ sprtmr spr_u201C_;
    private int spr_u2018_;
    public static final /* enum */ sprtmr spr_u2020_;
    private String spr_u2026_;
    private static final /* synthetic */ sprtmr[] spr_u203C_;
    public static final /* enum */ sprtmr spr_u201D_;
    public static final /* enum */ sprtmr spr_u2031_;

    public static sprtmr[] values() {
        return (sprtmr[])spr_u203C_.clone();
    }

    private sprtmr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2018_ = value;
    }

    public static sprtmr spr_u21C6__u253F_(long value) {
        int a;
        sprtmr[] a2 = sprtmr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprcdh.spr_u2156__u201C_("}M\u0013JRTV\u0002GJZQ\u0013fZCTPROpM]QGPRK]VaG_CGK\\L@JZR"));
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    public static sprtmr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprtmr.class, name);
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    static {
        spr_u2031_ = new sprtmr(sprmnja.spr_u2156__u201C_("(\u0017(\u001d"), 0, sprcdh.spr_u2156__u201C_("}M]G"), -1);
        spr_u2020_ = new sprtmr(sprmnja.spr_u2156__u201C_("\u001b.\u0011*\u001c"), 1, sprcdh.spr_u2156__u201C_("a[K_F"), 0);
        spr_u201D_ = new sprtmr(sprmnja.spr_u2156__u201C_("\"\u001d5\u001b#\u0016\"\u0019(\f"), 2, sprcdh.spr_u2156__u201C_("wG@AVLWC]V"), 1);
        spr_u201C_ = new sprtmr(sprmnja.spr_u2156__u201C_("5\u001d*\u001e"), 3, sprcdh.spr_u2156__u201C_("`G_D"), 2);
        sprtmr[] sprtmrArray = new sprtmr[4];
        sprtmrArray[0] = spr_u2031_;
        sprtmrArray[1] = spr_u2020_;
        sprtmrArray[2] = spr_u201D_;
        sprtmrArray[3] = spr_u201C_;
        spr_u203C_ = sprtmrArray;
    }
}

