/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprrcy
 *  com.spire.presentation.packages.sprzwq
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprrcy;
import com.spire.presentation.packages.sprzwq;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spregs
extends recovery.build.EnumBase<spregs> {
    public static final /* enum */ spregs spr_u2018_;
    private String spr_u2020_;
    private static final /* synthetic */ spregs[] spr_u2026_;
    public static final /* enum */ spregs spr_u203C_;
    public static final /* enum */ spregs spr_u201D_;
    private int spr_u2031_;

    public static spregs spr_u3181__u2547_(long value) {
        int a;
        spregs[] a2 = spregs.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprrcy.spr_u2156__u201C_("\u0019\u001bw\u001c6\u00022T#\u001c>\u0007w\u0007.\u00195\u001b;\u001b0\r\u0003\r'\u0011"));
    }

    private spregs(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u2031_ = value;
    }

    public static spregs valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spregs.class, name);
    }

    public static spregs[] values() {
        return (spregs[])spr_u2026_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    static {
        spr_u203C_ = new spregs(sprzwq.spr_u2156__u201C_("G\u001aE\u001eV\u0013W"), 0, "Default", -1);
        spr_u2018_ = new spregs(sprrcy.spr_u2156__u201C_("\u00141\u0019 \u0012&\b5\u001b=\u0010:\u001a1\u0019 "), 1, sprzwq.spr_u2156__u201C_("\u001cf1w:q\u0000B3j8m2f1w"), 0);
        spr_u201D_ = new spregs(sprrcy.spr_u2156__u201C_("=\u0019'\u0012 \b5\u001b=\u0010:\u001a1\u0019 "), 2, sprzwq.spr_u2156__u201C_("J1p:w\u0000B3j8m2f1w"), 1);
        spregs[] spregsArray = new spregs[3];
        spregsArray[0] = spr_u203C_;
        spregsArray[1] = spr_u2018_;
        spregsArray[2] = spr_u201D_;
        spr_u2026_ = spregsArray;
    }
}

